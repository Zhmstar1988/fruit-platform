# 测试策略

## 分层金字塔

```
        /\  E2E           (少量, k6 + Selenium)
       /  \  集成/契约     (中等, Spring Boot Test + Pact)
      /----\ 单元          (大量, JUnit 5 + Mockito)
     /      \
    /________\
```

## 覆盖率目标

| 类型 | 目标 |
|------|------|
| 单元测试 | > 70% 行覆盖 |
| 服务集成测试 | 覆盖核心业务路径 |
| 契约测试 | 所有 Feign Client + MQ Topic |
| E2E | Top 10 核心用户旅程 |
| 混沌 | 3 个场景 (Pod 杀/网络断/DB 慢) |
| 压测 | 目标 QPS 10 万 |

## 测试框架

| 类型 | 框架 |
|------|------|
| 单元 | JUnit 5 + Mockito + AssertJ |
| 集成 | Spring Boot Test + TestContainers |
| 契约 | Pact + Spring Cloud Contract |
| E2E | Selenium + REST Assured |
| 混沌 | Chaos Mesh |
| 压测 | k6 + JMeter |
| 安全 | OWASP ZAP + Semgrep + Trivy |
