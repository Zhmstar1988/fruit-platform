# 04 - 数据建模

## 核心 ER 图

```
┌──────────────┐     ┌──────────────┐     ┌──────────────┐
│   Member     │─────│    Order     │─────│    Fruit     │
│ (fruit_user) │1   N│(fruit_order) │N   1│ (fruit_*)    │
└──────────────┘     └──────┬───────┘     └──────┬───────┘
             │               │                    │
             │               ▼                    ▼
             │        ┌──────────────┐     ┌──────────────┐
             │        │   Payment    │     │  Inventory   │
             │        │(fruit_payment)│    │(fruit_inv)   │
             │        └──────────────┘     └──────────────┘
             │               │                    │
             ▼               ▼                    ▼
       ┌──────────────┐ ┌──────────────┐  ┌──────────────┐
       │  Promotion   │ │   Coupon     │  │  FlashSale   │
       └──────────────┘ └──────────────┘  └──────────────┘
```

## CQRS

### 写模型 (MySQL + ShardingSphere)
- `fruit_product_{0..3}.fruit_{0..3}` - 写
- `fruit_order_{0..3}.order_{0..3}` - 写

### 读模型 (Elasticsearch)
- ES 索引 `fruit` - IK 双分词 + Completion Suggest + Pinyin
- 来源：Outbox CDC → RocketMQ `FRUIT_CREATED/UPDATED/OFF_SHELF` → Search 服务消费

### 快照
- 订单创建时对 Fruit DO 做 JSON 快照，存 `fruit_snapshot_json`，防止后续水果价格/详情变更影响历史订单展示

## Outbox CDC

```
Fruit 服务 (写库)
    ↓ 保存水果 + 写 outbox 表 (同事务)
outbox 表
    ↓ 轮询 Job / Debezium
RocketMQ FRUIT_UPDATED
    ↓
Search 服务 → 写 ES
    ↓
Fruit 热门榜 Redis ZSet 实时更新
```

## 水果分类树 (Materialized Path)

| id | name | path | level |
|----|------|------|-------|
| 1 | 热带水果 | /1/ | 1 |
| 11 | 香蕉 | /1/11/ | 2 |
| 111 | 进口香蕉 | /1/11/111/ | 3 |

查询子树：`WHERE path LIKE '/1/11/%'`
