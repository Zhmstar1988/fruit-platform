# 05 - 数据库架构

## 数据库清单 (12 业务库 + 3 平台库)

| 库 | 用途 | 分片 |
|----|------|------|
| fruit_product_0/1/2/3 | 水果商品写库 | 4 库 4 表 (ShardingSphere) |
| fruit_user | 用户/会员 | 单库 |
| fruit_merchant | 商家 | 单库 |
| fruit_inventory | 库存 | 单库 (Redis 为主) |
| fruit_order_0/1/2/3 | 订单写库 | 4 库 4 表 |
| fruit_payment | 支付 | 单库 |
| fruit_search | Search 服务 (无 MySQL，用 ES) | - |
| fruit_promotion | 优惠券+秒杀 | 单库 (秒杀库存 Redis) |
| fruit_reporting | ClickHouse | MergeTree 宽表 |
| lease_seata | Seata undo_log/global | 单库 |
| lease_config | Nacos/Topic 注册 | 单库 |
| lease_ops | 运维 | 单库 |

## ShardingSphere 策略 (fruit 商品)

```yaml
# ShardingSphere 4 库 4 表
actual-data-nodes: ds$->{0..3}.fruit$->{0..3}
database-strategy: INLINE id -> ds{id % 4}
table-strategy:    INLINE id -> fruit{id % 4}
```

## RPO/RTO 指标

| 层级 | RPO | RTO |
|------|-----|-----|
| MySQL 主从 | < 1s | < 30s |
| Redis Cluster | < 1s | < 10s |
| RocketMQ | 0 | < 30s |
| Elasticsearch | < 5s | < 1min |
| ClickHouse | < 1min | < 5min |
