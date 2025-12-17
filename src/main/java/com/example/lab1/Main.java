package com.example.lab1;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(SpringConfig.class);

        PC myPc = context.getBean(PC.class);

        System.out.println("\n--- Step 1: Print Specs ---");
        myPc.printSpecs();

        System.out.println("\n--- Step 2: Turn On ---");
        myPc.turnOn();

        System.out.println("\n--- Step 3: Install Software ---");
        myPc.installSoftware("IntelliJ IDEA");

        context.close();
    }
}
