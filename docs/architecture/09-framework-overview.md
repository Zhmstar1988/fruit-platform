# 09 - 框架与技术选型

## 项目框架

```
fruit-platform/
├── pom.xml                 # Parent POM - 版本管理
├── platform/
│   ├── common-core/        # 核心组件
│   └── common-starter/     # 自动装配
├── apps/
│   ├── gateway/            # API Gateway
│   ├── auth/               # 认证授权
│   ├── user/               # 用户会员
│   ├── merchant/           # 商家
│   ├── fruit/              # 水果商品 (product)
│   ├── inventory/          # 库存
│   ├── order/              # 订单
│   ├── payment/            # 支付
│   ├── search/             # 搜索
│   ├── promotion/          # 促销
│   ├── reporting/          # 报表
│   └── ops/                # 运维
├── infra/                  # 基础设施 Docker + Nacos + Prometheus
├── deploy/                 # Helm + K8s + Istio + ArgoCD
├── ci/                     # Jenkinsfile + GitHub Actions
├── db/                     # Schema + Flyway + ES + ClickHouse
├── scripts/                # 4 Shell scripts
├── docs/                   # 23 文档
├── frontends/
│   ├── web-c/              # Vue3 C 端
│   └── console/            # Vue3 B 端 Admin
└── legacy/                 # 原始单体备份
```

## 技术选型 (15 类)

| 类别 | 选型 | 版本 |
|------|------|------|
| JDK | OpenJDK | 17 |
| Framework | Spring Boot | 3.2.5 |
| Cloud | Spring Cloud | 2023.0.1 |
| Alibaba | Spring Cloud Alibaba | 2023.0.1.0 |
| ORM | MyBatis-Plus | 3.5.5 |
| 分库分表 | ShardingSphere | 5.5.1 |
| DB | MySQL | 8.0.33 |
| 分布式事务 | Seata | 2.0.0 |
| 注册配置 | Nacos | 2.3.2 |
| 限流熔断 | Sentinel | 1.8.6 |
| 消息 | RocketMQ | 5.2.0 |
| 缓存 | Redis Cluster + Redisson | 7.2.4 / 3.27.2 |
| 搜索 | Elasticsearch + IK | 8.13.2 |
| 可观测 | OTel + Prometheus + Grafana + SkyWalking | 1.35 / latest |
| 部署 | Docker + Helm + K8s + Istio | latest |
