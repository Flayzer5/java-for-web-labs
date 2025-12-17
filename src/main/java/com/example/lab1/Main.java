package com.example.lab1;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(SpringConfig.class);

        PC myPc = context.getBean(PC.class);

        myPc.printSpecs();

        context.close();
    }
}
