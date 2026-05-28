package com.example.aopdemo.hackathon.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.example.aopdemo.hackathon.service.GameGearService.create*(..)) || execution(* com.example.aopdemo.hackathon.service.GameGearService.update*(..)) || execution(* com.example.aopdemo.hackathon.service.GameGearService.patch*(..))")
    public void logMethodName(JoinPoint joinPoint) {
        System.out.println("Executing method: " + joinPoint.getSignature().getName());
    }
}

