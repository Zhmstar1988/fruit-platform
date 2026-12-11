# 06 - 缓存架构

## Redis Key 清单

| Key | 类型 | TTL | 服务 |
|-----|------|-----|------|
| FRUIT_HOT_TOP | ZSet | - | fruit |
| FRUIT_SEASONAL_PRICE:{fruitId} | String | 当季 | fruit |
| MEMBER_POINTS:{userId} | String | - | user |
| MEMBER_PROFILE:{userId} | Hash | 1h | user |
| INVENTORY_STOCK:{skuId} | String | - | inventory |
| INVENTORY_LOCK:{skuId} | Redisson Lock | 30s | inventory |
| ORDER_IDEMPOTENT:{userId}:{fruitId}:{date} | String | 5min | order |
| ORDER_STATUS_LOCK:{orderId} | Redisson Lock | 30s | order |
| PAYMENT_NONCE:{paymentNo} | String | 5min | payment |
| USER_LOGIN_FAIL:{username} | String | 30min | auth |
| SMS_CODE:{phone} | String | 5min | auth |
| COUPON_USER:{couponId}:{userId} | Set | - | promotion |
| FLASH_SALE_STOCK:{saleId} | String | - | promotion |
| FLASH_SALE_USER:{saleId}:{userId} | Set | - | promotion |
| RATE_LIMIT:{service}:{method} | String | 1s | gateway |

## 缓存三问题

| 问题 | 策略 |
|------|------|
| 穿透 | Key 不存在时返回空值 + SETNX 防回源 + 布隆过滤器 |
| 击穿 | Redisson 分布式锁 Double Check + 互斥锁重建 |
| 雪崩 | 过期时间加随机值 + 多级缓存 (Caffeine + Redis) |

## Lua 4 脚本 (Inventory)

1. **reserve** - 原子锁定库存
2. **decrease** - 扣减已锁定 + 释放
3. **release** - 释放未完成的锁定
4. **batch_check** - Redis Pipeline 批量检查

```lua
-- reserve script
local stock = tonumber(redis.call('GET', KEYS[1]) or 0)
local reserved = tonumber(redis.call('GET', KEYS[2]) or 0)
if stock - reserved >= tonumber(ARGV[1]) then
  redis.call('INCRBY', KEYS[2], ARGV[1])
  return 1
end
return 0
```
