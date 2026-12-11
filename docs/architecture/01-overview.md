# 01 - 系统总览

## 原始单体 vs 微服务平台

| 维度 | 原始 springboot51rqt | 飘香水果分布式平台 |
|------|----------------------|--------------------|
| 架构 | 单体 Spring Boot 2.2.2 | 12 微服务 + Gateway + K8s + Istio |
| 包路径 | `com.*` | `com.fruit.{service}` |
| 数据库 | MySQL 单库单表 | MySQL 10 库 + ShardingSphere 4 库 4 表 + ClickHouse |
| 缓存 | 无 | Redis Cluster 6 节点 + Redisson + Caffeine |
| 消息 | 无 | RocketMQ 5.2.0（延迟 + 事务 + DLQ） |
| 事务 | 本地 @Transactional | Seata AT + Saga + 最终一致性 |
| 搜索 | 无 | Elasticsearch 8.13 + IK 双分词 + Pinyin + Completion Suggest |
| 可观测 | 无 | Prometheus + Grafana + Loki + SkyWalking + OpenTelemetry |
| 部署 | 裸机 jar | Docker + Helm + K8s + Istio + ArgoCD |
| 压测能力 | < 100 QPS | 10 万 QPS (目标) |
| 安全 | JWT 简单签名 | RS256 双 Token + RBAC + 风控 8 规则 |

## 技术栈一览

```
┌──────────────────────────────────────────────────────────┐
│                   飘香水果分布式平台                      │
├──────────────────────────────────────────────────────────┤
│ API 网关 │ Gateway (Spring Cloud Gateway + Sentinel + JWT) │
├──────────┴──────────┬──────────┬──────────┬─────────────┤
│  认证服务  │  用户服务  │ 商家服务 │ 水果(商品)服务│
│ auth:8081 │ user:8082 │merchant │ fruit:8084  │
├──────────┼──────────┼──────────┼─────────────┤
│  库存服务  │  订单服务  │ 支付服务  │ 搜索服务      │
│inventory │ order     │ payment  │ search      │
├──────────┼──────────┼──────────┴─────────────┤
│  促销服务  │  报表服务  │ 运维服务                │
│promotion │ reporting │ ops                    │
├──────────┴──────────┴────────────────────────┤
│ Nacos (注册/配置) │ Sentinel (限流/熔断)        │
│ RocketMQ 5.2.0   │ Seata 2.0.0 (分布式事务)   │
│ Redis Cluster 6  │ ShardingSphere 5.5.1       │
│ ES 8.13          │ ClickHouse 23.8             │
├──────────────────────────────────────────────┤
│ Docker Compose (30+容器) │ Helm + K8s           │
│ Istio (mTLS/灰度/流量治理) │ ArgoCD (GitOps)     │
│ Jenkins + GitHub Actions │ Prometheus + Grafana │
└──────────────────────────────────────────────┘
```
