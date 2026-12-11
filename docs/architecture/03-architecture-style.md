# 03 - 架构风格与 ADR

## 决策表

| # | 决策 | 选择 | 理由 |
|---|------|------|------|
| ADR-001 | 微服务 vs 模块化单体 | 微服务 12 个 | 论文项目 + 演示价值 |
| ADR-002 | 服务拆分粒度 | DDD Bounded Context | 避免过早微服务化 |
| ADR-003 | 分布式事务 | Seata AT 主 + Saga 辅 | 业务场景清晰 |
| ADR-004 | 服务网关 | Spring Cloud Gateway | 生态成熟 |
| ADR-005 | 注册/配置中心 | Nacos | 阿里系全家桶 |
| ADR-006 | 限流熔断 | Sentinel | 与 Nacos 集成好 |
| ADR-007 | 消息队列 | RocketMQ 5.2.0 | 事务/延迟/DQL |
| ADR-008 | 搜索引擎 | Elasticsearch 8.13 + IK | 中文分词 |
| ADR-009 | 分布式锁 | Redisson + 切面 | 简单易用 |
| ADR-010 | 分库分表 | ShardingSphere 4 库 4 表 | 订单 4 库 16 表 |
| ADR-011 | 可观测性 | OpenTelemetry + Prometheus + Grafana | 业界标准 |
| ADR-012 | 部署 | Helm + K8s + Istio + ArgoCD | 生产级 |

## 一致性策略

| 场景 | 一致性模式 | 技术 |
|------|-----------|------|
| 下单 → 扣库存 → 支付 → 写快照 | 强一致 | Seata AT |
| 水果创建 → 搜 ES | 最终一致 | Outbox CDC → RocketMQ |
| 订单超时关闭 | 最终一致 | 延迟消息 + Cron 双保险 |
| 积分累计 | 最终一致 | Redis + MQ |
| 报表聚合 | 最终一致 | ClickHouse + 定时 ETL |

## ADR-001 完整示例

```
# ADR-001: 采用 12 微服务架构替代单体
状态：已采纳
背景：原始单体 springboot51rqt 承载 CQRS/ES/Saga 复杂度不够
决策：拆为 12 个服务，Gateway 统一入口，RocketMQ 异步解耦
后果：运维复杂度上升，需要 K8s + Istio + 完整可观测
```
