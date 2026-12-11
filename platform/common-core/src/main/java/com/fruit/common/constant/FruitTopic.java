package com.fruit.common.constant;

public final class FruitTopic {
    // 水果服务
    public static final String FRUIT_CREATED = "FRUIT_CREATED";
    public static final String FRUIT_UPDATED = "FRUIT_UPDATED";
    public static final String FRUIT_OFF_SHELF = "FRUIT_OFF_SHELF";
    public static final String FRUIT_SEASONAL_PRICE_UPDATE = "FRUIT_SEASONAL_PRICE_UPDATE";

    // 订单服务
    public static final String ORDER_CREATED = "ORDER_CREATED";
    public static final String ORDER_PAID = "ORDER_PAID";
    public static final String ORDER_SHIPPED = "ORDER_SHIPPED";
    public static final String ORDER_COMPLETED = "ORDER_COMPLETED";
    public static final String ORDER_REFUNDED = "ORDER_REFUNDED";
    public static final String ORDER_TIMEOUT = "ORDER_TIMEOUT";

    // 库存服务
    public static final String INVENTORY_RESERVED = "INVENTORY_RESERVED";
    public static final String INVENTORY_DECREASED = "INVENTORY_DECREASED";
    public static final String INVENTORY_RELEASED = "INVENTORY_RELEASED";

    // 支付服务
    public static final String PAYMENT_SUCCESS = "PAYMENT_SUCCESS";
    public static final String PAYMENT_FAILED = "PAYMENT_FAILED";

    // 促销服务
    public static final String PROMOTION_COUPON_EXPIRE = "PROMOTION_COUPON_EXPIRE";
    public static final String PROMOTION_FLASH_SALE_END = "PROMOTION_FLASH_SALE_END";

    // 用户服务
    public static final String MEMBER_LEVEL_UP = "MEMBER_LEVEL_UP";

    // 报表
    public static final String REPORTING_AGGREGATE = "REPORTING_AGGREGATE";

    private FruitTopic() {}
}
