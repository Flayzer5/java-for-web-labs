package com.example.lab1.aspects;

import org.aspectj.lang.annotation.Pointcut;

public class MyPointcuts {

    @Pointcut("execution(* com.example.lab1.model.PC.*(..))")
    public void allPcMethods() {}

    @Pointcut("execution(public void com.example.lab1.model.PC.printSpecs())")
    public void printSpecsMethod() {}

    @Pointcut("execution(* com.example.lab1.model.PC.install*(String))")
    public void installMethods() {}
}
