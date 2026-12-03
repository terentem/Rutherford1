package com.fuib.rutherford.aop.logging;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {
    @Pointcut("execution(* com.fuib.rutherford.controller.*.*(..))")
    public void logController() {
    }

    @Around("logController()")
    public Object log(ProceedingJoinPoint point) throws Throwable {
        String enterLog = "Enter to [{}] with parameters [{}={}]";
        String exitLog = "Exit from [{}] with [{}] ms.";

        MethodSignature signature = (MethodSignature) point.getSignature();
        String methodName = point.getTarget().getClass().getSimpleName() +"."+ signature.getName();
        Object[] args = point.getArgs();

        log.info(enterLog, methodName,signature.getParameterNames(), args );
        long startTime = System.nanoTime();
        Object result = point.proceed();
        long executionTime = (System.nanoTime() - startTime) / 1_000_000;
        log.info(exitLog,methodName, executionTime);

        return result;
    }
}
