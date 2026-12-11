package com.fruit.common.annotation;

import com.fruit.common.context.UserContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class AuditLogAspect {
    @Around("@annotation(al)")
    public Object around(ProceedingJoinPoint pjp, AuditLog al) throws Throwable {
        long start = System.currentTimeMillis();
        String user = UserContext.getUserId() == null ? "anonymous" : UserContext.getUserId();
        log.info("[AUDIT] module={}, action={}, user={}, args={}",
                al.module(), al.action(), user, pjp.getArgs());
        try {
            Object ret = pjp.proceed();
            log.info("[AUDIT] OK cost={}ms", System.currentTimeMillis() - start);
            return ret;
        } catch (Throwable t) {
            log.warn("[AUDIT] FAIL cost={}ms, err={}", System.currentTimeMillis() - start, t.getMessage());
            throw t;
        }
    }
}
