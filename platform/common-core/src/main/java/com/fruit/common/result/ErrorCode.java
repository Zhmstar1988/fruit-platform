package com.fruit.common.result;

import lombok.Getter;

/**
 * 60+ 错误码枚举
 */
@Getter
public enum ErrorCode {
    SUCCESS(0, "success"),

    // ========== 通用 1xxxx ==========
    SYSTEM_ERROR(10000, "系统内部错误"),
    PARAM_INVALID(10001, "参数无效"),
    PARAM_MISSING(10002, "参数缺失"),
    RESOURCE_NOT_FOUND(10003, "资源不存在"),
    DUPLICATE_REQUEST(10004, "重复请求"),
    CONCURRENT_CONFLICT(10005, "并发冲突"),
    RATE_LIMITED(10006, "触发限流"),
    CIRCUIT_OPEN(10007, "熔断器打开"),
    SERVICE_TIMEOUT(10008, "服务超时"),

    // ========== 认证 2xxxx ==========
    TOKEN_EXPIRED(20001, "Token 已过期"),
    TOKEN_INVALID(20002, "Token 无效"),
    TOKEN_MISSING(20003, "Token 缺失"),
    USER_NOT_AUTHENTICATED(20004, "用户未认证"),
    USER_NOT_AUTHORIZED(20005, "用户无权限"),
    PASSWORD_ERROR(20006, "密码错误"),
    ACCOUNT_LOCKED(20007, "账号已锁定"),
    ACCOUNT_DISABLED(20008, "账号已禁用"),
    SESSION_INVALID(20009, "会话失效"),
    SMS_CODE_ERROR(20010, "短信验证码错误"),
    SMS_CODE_EXPIRED(20011, "短信验证码过期"),

    // ========== 用户/会员 3xxxx ==========
    USER_NOT_FOUND(30001, "用户不存在"),
    USER_ALREADY_EXISTS(30002, "用户已存在"),
    MEMBER_NOT_FOUND(30003, "会员不存在"),
    MEMBER_LEVEL_INSUFFICIENT(30004, "会员等级不足"),
    POINTS_INSUFFICIENT(30005, "积分不足"),
    REALNAME_REQUIRED(30006, "需要实名认证"),

    // ========== 水果/商品 4xxxx ==========
    FRUIT_NOT_FOUND(40001, "水果不存在"),
    FRUIT_OFF_SHELF(40002, "水果已下架"),
    FRUIT_SNAPSHOT_MISMATCH(40003, "水果快照不匹配"),
    CATEGORY_NOT_FOUND(40004, "分类不存在"),
    SEASONAL_PRICE_EXPIRED(40005, "季节价格已过期"),
    FRESHNESS_EXPIRED(40006, "水果新鲜度已过期"),

    // ========== 库存 5xxxx ==========
    INVENTORY_NOT_FOUND(50001, "库存不存在"),
    INVENTORY_SHORTAGE(50002, "库存不足"),
    INVENTORY_ALREADY_DEDUCTED(50003, "库存已扣减"),
    STOCK_LOCK_TIMEOUT(50004, "库存锁定超时"),

    // ========== 订单 6xxxx ==========
    ORDER_NOT_FOUND(60001, "订单不存在"),
    ORDER_STATUS_INVALID(60002, "订单状态无效"),
    ORDER_ALREADY_PAID(60003, "订单已支付"),
    ORDER_ALREADY_CANCELLED(60004, "订单已取消"),
    ORDER_ALREADY_REFUNDED(60005, "订单已退款"),
    ORDER_TIMEOUT(60006, "订单超时"),
    ORDER_AMOUNT_MISMATCH(60007, "订单金额不匹配"),
    IDEMPOTENT_DUPLICATE(60008, "幂等请求重复"),
    SNAPSHOT_CONFLICT(60009, "快照冲突"),

    // ========== 支付 7xxxx ==========
    PAYMENT_FAILED(70001, "支付失败"),
    PAYMENT_NOT_FOUND(70002, "支付单不存在"),
    PAYMENT_STATUS_INVALID(70003, "支付状态无效"),
    REFUND_FAILED(70004, "退款失败"),
    SIGNATURE_INVALID(70005, "签名校验失败"),
    CHANNEL_UNAVAILABLE(70006, "支付渠道不可用"),

    // ========== 促销 8xxxx ==========
    COUPON_NOT_FOUND(80001, "优惠券不存在"),
    COUPON_EXPIRED(80002, "优惠券已过期"),
    COUPON_ALREADY_USED(80003, "优惠券已使用"),
    COUPON_CONDITION_NOT_MET(80004, "优惠券使用条件不满足"),
    FLASH_SALE_NOT_FOUND(80005, "秒杀活动不存在"),
    FLASH_SALE_ENDED(80006, "秒杀活动已结束"),
    FLASH_SALE_STOCK_SOLD_OUT(80007, "秒杀库存已售罄"),
    FLASH_SALE_USER_LIMIT(80008, "用户秒杀数量超限"),

    // ========== 商家 9xxxx ==========
    MERCHANT_NOT_FOUND(90001, "商家不存在"),
    MERCHANT_NOT_APPROVED(90002, "商家未审核通过"),
    MERCHANT_DISABLED(90003, "商家已禁用"),
    DEPOSIT_INSUFFICIENT(90004, "保证金不足"),

    // ========== 搜索 Axxxx ==========
    SEARCH_EMPTY(100001, "搜索结果为空"),
    ES_UNAVAILABLE(100002, "ES 不可用"),

    // ========== Seata / 分布式 ==========
    DISTRIBUTED_TX_ROLLBACK(110001, "分布式事务回滚"),
    LOCK_ACQUIRE_FAILED(110002, "分布式锁获取失败"),
    MQ_SEND_FAILED(110003, "MQ 发送失败");

    private final int code;
    private final String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
