package com.example.lab1;

public class PC {
    private Monitor monitor;
    private String name;

    public void setMonitor(Monitor monitor) {
        this.monitor = monitor;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void printSpecs() {
        System.out.println("PC Name: " + name);
        System.out.println("Display: " + monitor);
    }
}
