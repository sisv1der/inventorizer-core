package ru.yarigo.inventorizer.core.aop.logging;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class ServiceLoggingAspect {
    @Pointcut("ru.yarigo.inventorizer.core.aop.Pointcuts.allServiceMethods()")
    public void allServiceMethods() {}

    @Around("allServiceMethods()")
    public Object aroundAllServiceMethods(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        String serviceName = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();

        log.info("[{}] | Method {}.{} entered with args: {}",
                Instant.now(),
                serviceName,
                methodName,
                Arrays.toString(args)
        );

        Object result;
        try {
            result = joinPoint.proceed();
        }
        catch (Throwable throwable) {
            log.error("[{}] | Method {}.{} FAILED with error: {}",
                    Instant.now(),
                    serviceName,
                    methodName,
                    throwable.getMessage(),
                    throwable
            );
            throw throwable;
        }

        long duration = System.currentTimeMillis() - startTime;
        log.info("[{}] | Method {}.{} returned: [{}] | Duration: {} ms",
                Instant.now(),
                serviceName,
                methodName,
                result,
                duration
        );

        return result;
    }
}
