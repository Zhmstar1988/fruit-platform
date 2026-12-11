package com.fruit.common.constant;

public final class FruitRedisKey {
    public static final String FRUIT_HOT_TOP = "FRUIT_HOT_TOP";                // ZSet 水果热门榜
    public static final String FRUIT_SEASONAL_PRICE = "FRUIT_SEASONAL_PRICE:%s"; // 季节价格
    public static final String MEMBER_POINTS = "MEMBER_POINTS:%s";              // 会员积分
    public static final String MEMBER_PROFILE = "MEMBER_PROFILE:%s";             // 会员信息热点缓存
    public static final String INVENTORY_STOCK = "INVENTORY_STOCK:%s";          // 库存数量
    public static final String INVENTORY_LOCK = "INVENTORY_LOCK:%s";             // 库存锁
    public static final String ORDER_IDEMPOTENT = "ORDER_IDEMPOTENT:%s:%s:%s";  // 订单幂等
    public static final String ORDER_STATUS_LOCK = "ORDER_STATUS_LOCK:%s";       // 订单状态机锁
    public static final String PAYMENT_NONCE = "PAYMENT_NONCE:%s";               // 支付防重放
    public static final String USER_LOGIN_FAIL = "USER_LOGIN_FAIL:%s";           // 登录失败次数
    public static final String SMS_CODE = "SMS_CODE:%s";                         // 短信验证码
    public static final String CAPTCHA = "CAPTCHA:%s";                           // 图形验证码
    public static final String COUPON_USER = "COUPON_USER:%s:%s";               // 用户已领券
    public static final String FLASH_SALE_STOCK = "FLASH_SALE_STOCK:%s";         // 秒杀库存
    public static final String FLASH_SALE_USER = "FLASH_SALE_USER:%s:%s";        // 秒杀用户限购
    public static final String RATE_LIMIT = "RATE_LIMIT:%s:%s";                  // 限流计数器
    public static final String SEATA_GLOBAL_LOCK = "SEATA_GLOBAL_LOCK:%s";

    private FruitRedisKey() {}
}
