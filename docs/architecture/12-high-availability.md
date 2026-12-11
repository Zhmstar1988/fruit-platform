# 12 - 高可用架构

## SLA 指标

| 服务 | SLA | 部署副本 |
|------|-----|---------|
| Gateway | 99.99% | 8 |
| Auth | 99.99% | 6 |
| Fruit | 99.95% | 8 |
| Order | 99.95% | 10 |
| Inventory | 99.95% | 6 |
| Payment | 99.99% | 6 |
| Search | 99.9% | 4 |
| Promotion | 99.9% | 4 |
| User | 99.95% | 6 |
| Merchant | 99.9% | 2 |
| Reporting | 99.9% | 2 |
| Ops | 99.99% | 2 |

## AZ + Pod Anti-Affinity

- 每个 Deployment Pod 分布在 ≥ 2 AZ
- Pod Anti-Affinity：同服务 Pod 不调度到同一 Node
- Pod DisruptionBudget：minAvailable 2

## 优雅关闭

```yaml
lifecycle:
  preStop:
    exec: { command: ["/bin/sh","-c","sleep 15"] }
terminationGracePeriodSeconds: 30
```

1. Pod 收到 SIGTERM
2. Kubernetes 从 Service endpoints 移除该 Pod（不再接新流量）
3. preStop sleep 15s 等待 in-flight 请求完成
4. JVM shutdown hook: Seata/TCC 资源释放 + RocketMQ 消费者 graceful shutdown
5. 剩余请求在 30s 内完成，Pod 终止

## 熔断矩阵 (Sentinel)

| 调用方 | 被调方 | 熔断策略 |
|--------|--------|---------|
| Gateway | * | 慢比例 80%/500ms |
| Order | Inventory | 错误 20% |
| Order | Payment | 错误 10% |
| Order | Fruit | 半开后快速恢复 |
| Search | ES | 熔断降级返回缓存 |

## Redis Cluster 故障切换

- Redis Cluster 6 节点，3 Master + 3 Slave
- Master 挂 → Slave 自动升主
- Redisson 客户端自动感知拓扑变更
- 连接池熔断 + 快速重连
