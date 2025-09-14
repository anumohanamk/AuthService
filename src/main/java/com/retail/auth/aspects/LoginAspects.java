package com.retail.auth.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
public class LoginAspects {
   
	@Before("execution(* com.retail.auth..*(..))")
    public void logEntryMessages(JoinPoint joinPoint) {
        System.out.println("Entering method - " + joinPoint.getSignature().getName());
    }

    @After("execution(* com.retail.auth..*(..))")
    public void logExitMessages(JoinPoint joinPoint) {
        System.out.println("Exiting method - " + joinPoint.getSignature().getName());
    }


    
}
