package com.examly.springapp.aop;

import java.util.Arrays;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AOP 
{
    @Before("execution(* com.examly.springapp.service.*.*(..))")
    public void logBefore(JoinPoint joinPoint)
    {
        Logger logger=LoggerFactory.getLogger(joinPoint.getTarget().getClass());
        logger.info("Entering:{} with arg:{}", joinPoint.getSignature().getName(),Arrays.toString(joinPoint.getArgs()));
    }

    @After("execution(* com.examly.springapp.service.*.*(..))")
    public void logAfter(JoinPoint joinPoint)
    {
        Logger logger=LoggerFactory.getLogger(joinPoint.getTarget().getClass());
        logger.info("Entering:{} with arg:{}",joinPoint.getSignature().getName(),Arrays.toString(joinPoint.getArgs()));
    }
}
