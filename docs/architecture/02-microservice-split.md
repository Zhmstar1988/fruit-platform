# 02 - 微服务拆分与统一语言

## Bounded Context 划分

| 服务 | 端口 | 包 | 核心职责 | 对应单体实体 |
|------|------|----|----------|--------------|
| Gateway | 8080 | gateway | 路由/JWT/Sentinel 网关/灰度/WAF | - |
| Auth | 8081 | auth | OAuth2 双 Token/风控锁30min/RBAC | Token, User(Admin) |
| User | 8082 | user | 会员积分等级实名风控 | Huiyuan, Yonghu, Jifen |
| Merchant | 8083 | merchant | 商家状态机/保证金/结算 | - |
| Fruit (Product) | 8084 | product | 商品 CQRS/Seata/4库4表/季节价格/新鲜度 | Shuiguo, Huiyuanshuiguo |
| Inventory | 8085 | inventory | Redis Lua 4脚本/16段SKU锁/Seata | - |
| Order | 8086 | order | Seata AT 主协调/10状态机/幂等SETNX | Goumaishuiguodingdan |
| Payment | 8087 | payment | RSA2 验签 Alipay/Wechat/Seata/对账 | - |
| Search | 8088 | search | ES8 IK 双分词/completion/CDC | - |
| Promotion | 8089 | promotion | 优惠券/秒杀/满减 | - |
| Reporting | 8090 | reporting | ClickHouse MergeTree/3聚合Cron | - |
| Ops | 8091 | ops | Nacos/Sentinel/Seata健康检查/紧急停服 | - |

## 统一语言 (Ubiquitous Language)

| 统一术语 | 含义 | 服务 |
|---------|------|------|
| Fruit/SKU | 水果库存单元，包含价格/图片/积分兑换 | fruit, inventory |
| Category | 水果分类树，materialized path | fruit |
| Order | 订单，10 状态机，Seata AT 主协调者 | order |
| Inventory | 库存，包含 total/reserved/sold | inventory |
| Promotion | 优惠券 + 秒杀 + 满减活动 | promotion |
| Seasonal Price | 应季水果特殊价格策略 | fruit |
| Freshness | 新鲜度，过期预警 Cron | fruit, ops |
| Member | 会员（积分/等级/折扣/实名） | user |
| Merchant | 商家（独立引入，单体未体现） | merchant |
| CDC | Outbox → RocketMQ → ES 读模型同步 | fruit, search |
| Hot Top | 热门水果排行榜 ZSet 实时更新 | fruit |

## 服务间通信

- 同步：OpenFeign + Sentinel（默认 fallback）
- 异步：RocketMQ 5.2.0（topic 列表见 `FruitTopic` 常量）
- 事务协同：Seata AT（order 主协调者 → inventory → payment → fruit snapshot）
