# 07 - 消息架构

## Topic 清单

### FRUIT (水果)
| Topic | Tag | 说明 | 延迟 |
|-------|-----|------|------|
| FRUIT_CREATED | fruit | 水果创建 | - |
| FRUIT_UPDATED | fruit | 水果更新 | - |
| FRUIT_OFF_SHELF | fruit | 水果下架 | - |
| FRUIT_SEASONAL_PRICE_UPDATE | fruit | 季节价格变化 | - |

### ORDER (订单)
| Topic | Tag | 说明 | 延迟 |
|-------|-----|------|------|
| ORDER_CREATED | order | 订单创建 | - |
| ORDER_PAID | order | 订单支付成功 | - |
| ORDER_SHIPPED | order | 订单发货 | - |
| ORDER_COMPLETED | order | 订单完成 | - |
| ORDER_REFUNDED | order | 订单退款 | - |
| ORDER_TIMEOUT | order | 订单超时关闭 | 30min (level=16) |

### INVENTORY (库存)
| Topic | Tag | 说明 |
|-------|-----|------|
| INVENTORY_RESERVED | inv | 库存锁定 |
| INVENTORY_DECREASED | inv | 库存扣减 |
| INVENTORY_RELEASED | inv | 库存释放 |

### PAYMENT (支付)
| Topic | Tag | 说明 |
|-------|-----|------|
| PAYMENT_SUCCESS | pay | 支付成功 |
| PAYMENT_FAILED | pay | 支付失败 |

### PROMOTION (促销)
| Topic | Tag | 说明 |
|-------|-----|------|
| PROMOTION_COUPON_EXPIRE | promo | 优惠券过期 |
| PROMOTION_FLASH_SALE_END | promo | 秒杀活动结束 |

### USER (会员)
| Topic | Tag | 说明 |
|-------|-----|------|
| MEMBER_LEVEL_UP | user | 会员等级升级 |

### REPORTING
| Topic | Tag | 说明 |
|-------|-----|------|
| REPORTING_AGGREGATE | report | 触发 ClickHouse 聚合 |

## 延迟消息 Level

| Level | 秒 |
|-------|----|
| 0 | 1 |
| 1 | 5 |
| 2 | 10 |
| 3 | 30 |
| 4 | 60 |
| 5 | 120 |
| ... | |
| 16 | 3600 (1h) |
| 17 | 7200 (2h) |

## DLQ 兜底

每个消费者配置 `maxReconsumeTimes = 3`，超过后消息进入 DLQ Topic `%ORIGIN_TOPIC%_DLQ`，由 Ops 服务定期扫描 + 告警 + 重投。
