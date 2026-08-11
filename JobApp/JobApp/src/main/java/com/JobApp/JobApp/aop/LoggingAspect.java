package com.JobApp.JobApp.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    private static final Logger LOGGER= LoggerFactory.getLogger(LoggingAspect.class);

    //return type, class.method-name(args)

    @Before("execution(* com.JobApp.JobApp.service..*.getJob(..))")
    public void logMethodCall(JoinPoint jp){
        LOGGER.info("Method Called "+jp.getSignature().getName());
    }
    @After("execution(* com.JobApp.JobApp.service..*.getJob(..))")
    public void logMethodExecuted(JoinPoint jp){
        LOGGER.info("Method Executed "+jp.getSignature().getName());
    }

    @AfterThrowing("execution(* com.JobApp.JobApp.service..*.getJob(..))")
    public void logMethodThrowing(JoinPoint jp){
        LOGGER.info("Method has some issue "+jp.getSignature().getName());
    }
    @AfterReturning("execution(* com.JobApp.JobApp.service..*.getJob(..))")
    public void logMethodReturning(JoinPoint jp){
        LOGGER.info("After Advice "+jp.getSignature().getName());
    }
}
