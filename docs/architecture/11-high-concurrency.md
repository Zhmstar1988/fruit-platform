# 11 - 高并发优化 (10 万 QPS)

## 5 层优化

### 1. 接入层
- CDN 静态资源 (图片/详情页 HTML)
- Nginx 负载均衡 + keepalive
- Gateway Sentinel 网关限流（按服务/按接口/按用户）

### 2. 网关层
- Sentinel 规则 3 维度：QPS / 并发 / 降级
- 灰度 x-gray-tag Header 分流
- Caffeine 本地缓存热点配置
- JWT 验签缓存

### 3. 应用层
- Caffeine + Redis 两级缓存
- 异步解耦：MQ 替代同步调用（订单创建 → MQ → 库存/支付）
- 线程池隔离：订单/支付/搜索各独立线程池
- BULKHEAD 隔离：舱壁模式避免雪崩
- CompletableFuture 并行：查询聚合接口多数据源并行拉

### 4. 缓存层
- Redis Cluster 6 节点分片
- Pipeline 批量
- Lua 原子库存
- ZSet 热门榜实时维护
- 秒杀库存 Redis 预扣减

### 5. 持久层
- ShardingSphere 4 库 4 表 + 垂直拆分
- ClickHouse 报表宽表 MergeTree + 预聚合
- ES Completion Suggest + Pinyin 搜索
- MySQL 主从读写分离
- 索引优化 + 慢查询治理

## 关键 QPS 指标 (目标)

| 接口 | 目标 QPS | P99 |
|------|---------|-----|
| 水果列表 | 50000 | 50ms |
| 热门榜 | 30000 | 10ms |
| 搜索 | 20000 | 100ms |
| 下单 | 5000 | 200ms |
| 秒杀下单 | 10000 | 300ms |
| 支付回调 | 3000 | 150ms |
