package com.fruit.common.annotation;

import java.lang.annotation.*;

/**
 * 幂等注解 - 默认 Redis SETNX + TTL
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Idempotent {
    /** SpEL 表达式 */
    String key();
    /** TTL 秒 */
    long expireSeconds() default 300;
    String prefix() default "fruit:idempotent:";
}
