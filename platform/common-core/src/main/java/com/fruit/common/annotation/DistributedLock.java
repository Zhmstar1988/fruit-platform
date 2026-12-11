package com.fruit.common.annotation;

import java.lang.annotation.*;

/**
 * Redisson 分布式锁切面注解
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface DistributedLock {
    /** SpEL 表达式解析锁 key */
    String key();
    /** 等待获取锁时间 (秒) */
    long waitTime() default 3;
    /** 锁持有时间 (秒), -1 = watchdog 自动续期 */
    long leaseTime() default -1;
    /** 锁前缀 */
    String prefix() default "fruit:lock:";
}
