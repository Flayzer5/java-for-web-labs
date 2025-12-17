package com.example.lab1.aspects;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    @Before("com.example.lab1.aspects.MyPointcuts.printSpecsMethod()")
    public void beforePrintSpecsAdvice() {
        System.out.println("=== AOP LOG: Someone is trying to see PC specs ===");
    }

    @Before("com.example.lab1.aspects.MyPointcuts.installMethods()")
    public void beforeInstallSoftwareAdvice() {
        System.out.println("=== AOP SECURITY: Checking permissions for installation... OK ===");
    }

    @Before("com.example.lab1.aspects.MyPointcuts.allPcMethods() && !com.example.lab1.aspects.MyPointcuts.printSpecsMethod()")
    public void beforeOtherMethodsAdvice() {
        System.out.println("=== AOP GENERAL: A method in PC was called ===");
    }
}
