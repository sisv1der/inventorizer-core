package ru.yarigo.inventorizer.core.aop.logging;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.Instant;
import java.util.Objects;

@Aspect
@Component
@Slf4j
public class RestControllerLoggingAspect {
    @Pointcut("ru.yarigo.inventorizer.core.aop.Pointcuts.allRestControllerMethods()")
    public void allRestControllersMethods() {}

    @Around("allRestControllersMethods()")
    public Object aroundAllRestControllersMethods(ProceedingJoinPoint joinPoint) throws Throwable {
        HttpServletRequest request = ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder.getRequestAttributes())).getRequest();
        long startTime = System.currentTimeMillis();

        log.info("[{}] | Request received: Method={}, URI={}, IP={}",
                Instant.now(),
                request.getMethod(),
                request.getRequestURI(),
                request.getRemoteAddr()
        );

        Object result = joinPoint.proceed();

        long duration = System.currentTimeMillis() - startTime;

        log.info("[{}] | Request completed: URI={}, Time={}ms, Status={}",
                Instant.now(),
                request.getRequestURI(),
                duration,
                getHttpStatus(result)
        );

        return result;
    }

    private int getHttpStatus(Object result) {
        if (result instanceof ResponseEntity<?> response) {
            return response.getStatusCode().value();
        }
        return 200;
    }
}
