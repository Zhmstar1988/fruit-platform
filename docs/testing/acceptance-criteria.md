# 验收标准

## 功能验收

- [ ] 12 个微服务启动成功，Nacos 注册
- [ ] Gateway 路由正确
- [ ] JWT 双 Token 认证 + 黑名单生效
- [ ] Seata AT 下单 → 库存 → 支付 → 快照 完整链
- [ ] 分布式事务任一环节失败，数据一致
- [ ] 库存 Lua 脚本原子性验证
- [ ] Fruit 热门榜 ZSet 实时更新
- [ ] ES 搜索 IK 双分词 + completion suggest
- [ ] RocketMQ Topic 列表完整
- [ ] 秒杀库存 Redis 预扣减
- [ ] 优惠券 5 种场景全通过
- [ ] 水果新鲜度过期 Cron
- [ ] 季节价格策略生效
- [ ] 会员等级升级 + 折扣
- [ ] 积分兑换水果

## 非功能验收

- [ ] P95 响应 < 200ms (水果列表)
- [ ] 10 万 QPS 压测通过
- [ ] Pod 故障注入 30s 恢复
- [ ] 无明显 CVE (Trivy 扫描)
- [ ] OTel Trace 全链路可追踪
- [ ] Prometheus/Grafana 看板正常
