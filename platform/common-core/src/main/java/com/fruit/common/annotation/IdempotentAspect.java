package com.fruit.common.annotation;

import com.fruit.common.exception.BizException;
import com.fruit.common.result.ErrorCode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.redisson.api.RBucket;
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
public class IdempotentAspect {
    private final RedissonClient redissonClient;
    private final ExpressionParser parser = new SpelExpressionParser();
    private final DefaultParameterNameDiscoverer discoverer = new DefaultParameterNameDiscoverer();

    @Around("@annotation(idp)")
    public Object around(ProceedingJoinPoint pjp, Idempotent idp) throws Throwable {
        MethodSignature ms = (MethodSignature) pjp.getSignature();
        String[] names = discoverer.getParameterNames(ms.getMethod());
        Object[] args = pjp.getArgs();
        EvaluationContext ctx = new StandardEvaluationContext();
        if (names != null) for (int i = 0; i < names.length; i++) ctx.setVariable(names[i], args[i]);
        Object val = parser.parseExpression(idp.key()).getValue(ctx);
        String fullKey = idp.prefix() + (val == null ? "" : val.toString());
        RBucket<String> bucket = redissonClient.getBucket(fullKey);
        boolean first = bucket.setIfAbsent("1", idp.expireSeconds(), TimeUnit.SECONDS);
        if (!first) throw new BizException(ErrorCode.IDEMPOTENT_DUPLICATE, "幂等请求重复: " + fullKey);
        try { return pjp.proceed(); }
        catch (Throwable t) { bucket.delete(); throw t; }
    }
}
