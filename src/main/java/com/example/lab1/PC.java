package com.example.lab1;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PC {

    @Autowired
    private Monitor monitor;

    @Value("${pc.name}")
    private String name;

    @PostConstruct
    public void init() {
        System.out.println(">> PC Bean is going through Init.");
    }

    @PreDestroy
    public void destroy() {
        System.out.println(">> PC Bean will be destroyed now.");
    }

    public void printSpecs() {
        System.out.println("PC Name: " + name);
        System.out.println("Display: " + monitor);
    }
}
