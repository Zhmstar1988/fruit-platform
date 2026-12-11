# 08 - 分布式事务

## Seata AT 模式调用链

```
Order.createOrder(userId, fruitId, quantity)
    │
    ├─ @GlobalTransactional(timeoutMills=600000)
    │
    ├─ [1] Order: 写 order 表 + undo_log (本地事务)
    │          │
    │          ├─ @DubboReference / Feign
    │          ▼
    ├─ [2] Inventory.reserveStock(skuId, qty, xid)
    │       └─ UPDATE inventory SET reserved = reserved + qty WHERE sku_id = ? AND total - reserved >= qty
    │          (undo_log 自动记录, 一阶段提交)
    │          │
    │          ├─ Feign
    │          ▼
    ├─ [3] Payment.createPayment(orderNo, amount, xid)
    │       └─ 调用 Alipay/Wechat 真实支付 (异步回调)
    │       └─ 写 payment 表
    │          │
    │          ├─ Feign
    │          ▼
    └─ [4] Fruit.snapshot(fruitId, xid)
            └─ 写 fruit_snapshot_json

全部成功 → TC 通知各 RM 二阶段 commit
任何失败 → TC 通知各 RM undo_log 回滚
```

## 四问题处理

| 问题 | 解决方案 |
|------|---------|
| 空回滚 | Seata 自动处理：全局事务提交前收到回滚请求 |
| 悬挂 | 全局事务 id 前置写入 Redis SETNX 占位，延迟请求到达时拒绝 |
| 幂等 | Branch ID 唯一约束 + undo_log 主键分支 |
| 隔离 | 全局锁机制 + SELECT ... FOR UPDATE（AT 模式自动处理） |

## Saga 模式场景

| 场景 | 正向 | 补偿 |
|------|------|------|
| 会员积分兑换水果 | 减积分 → 锁库存 → 创建兑换订单 | 加积分 → 释放库存 |

## TCC 模式 (备用)

资金类场景：Merchant 保证金扣减采用 TCC
```
Try: 检查 + 冻结资金
Confirm: 扣减冻结资金
Cancel: 解冻资金
```
