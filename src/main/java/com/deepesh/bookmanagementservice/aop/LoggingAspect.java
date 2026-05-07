package com.deepesh.bookmanagementservice.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    // Logs every method inside controller package
    @Around("execution(* com.deepesh.bookmanagementservice.controller..*(..))")
    public Object logControllerCalls(ProceedingJoinPoint joinPoint) throws Throwable {
        String method = joinPoint.getSignature().toShortString();
        log.info("➡️ ENTER: {}", method);

        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long duration = System.currentTimeMillis() - start;

        log.info("⬅️ EXIT: {} ({} ms)", method, duration);
        return result;
    }
}

