# 混沌测试

## 3 个场景

| # | 场景 | 注入方式 | 验证 |
|---|------|---------|------|
| 1 | Gateway Pod 被杀 | Chaos Mesh pod-kill | Sentinel 快速失败，流量切到其他 Pod |
| 2 | Inventory 响应慢 5s | Chaos Mesh network-delay | Order 熔断降级，Seata 回滚 |
| 3 | MySQL 主库不可用 | Chaos Mesh + Sentinel rules | 主从切换，业务短暂影响后恢复 |

## 验证标准

- 服务在 ≤ 30s 内恢复
- 无数据不一致
- 无雪崩蔓延
- 最终 SLA 99.95%
