package org.example.ss08javaservicebai04.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Aspect
@Component
public class LoggingAspect {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @AfterThrowing(pointcut = "execution(* org.example.ss08javaservicebai04.service.*.*(..))", throwing = "exception")
    public void logServiceException(JoinPoint joinPoint, Exception exception) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        String exceptionMessage = exception.getMessage();
        String timestamp = LocalDateTime.now().format(formatter);

        String logMessage = String.format(
                "[%s] SECURITY LOG - Exception thrown in Service Layer: [Class: %s] [Method: %s] [Exception: %s] [Message: %s]",
                timestamp,
                className,
                methodName,
                exception.getClass().getSimpleName(),
                exceptionMessage
        );

        System.out.println(logMessage);
    }
}

