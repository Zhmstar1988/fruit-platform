package com.fruit.common.annotation;

import com.fruit.common.exception.BizException;
import com.fruit.common.result.ErrorCode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.core.DefaultParameterNameDiscoverer;
import org.springframework.expression.EvaluationContext;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class DistributedLockAspect {
    private final RedissonClient redissonClient;
    private final ExpressionParser parser = new SpelExpressionParser();
    private final DefaultParameterNameDiscoverer discoverer = new DefaultParameterNameDiscoverer();

    @Around("@annotation(dl)")
    public Object around(ProceedingJoinPoint pjp, DistributedLock dl) throws Throwable {
        String key = parseKey(dl.key(), pjp);
        String lockKey = dl.prefix() + key;
        RLock lock = redissonClient.getLock(lockKey);
        boolean acquired = false;
        try {
            if (dl.leaseTime() > 0) {
                acquired = lock.tryLock(dl.waitTime(), dl.leaseTime(), TimeUnit.SECONDS);
            } else {
                acquired = lock.tryLock(dl.waitTime(), TimeUnit.SECONDS);
            }
            if (!acquired) {
                log.warn("[DistributedLock] acquire failed: {}", lockKey);
                throw new BizException(ErrorCode.LOCK_ACQUIRE_FAILED, "获取分布式锁失败: " + lockKey);
            }
            return pjp.proceed();
        } finally {
            if (acquired && lock.isHeldByCurrentThread()) lock.unlock();
        }
    }

    private String parseKey(String spEL, ProceedingJoinPoint pjp) {
        MethodSignature ms = (MethodSignature) pjp.getSignature();
        String[] names = discoverer.getParameterNames(ms.getMethod());
        Object[] args = pjp.getArgs();
        EvaluationContext ctx = new StandardEvaluationContext();
        if (names != null) for (int i = 0; i < names.length; i++) ctx.setVariable(names[i], args[i]);
        Object val = parser.parseExpression(spEL).getValue(ctx);
        return val == null ? "" : val.toString();
    }
}
