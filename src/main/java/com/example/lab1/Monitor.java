package com.example.lab1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Monitor {

    private Matrix matrix;

    @Value("${monitor.size}")
    private int size;

    @Autowired
    public Monitor(@Qualifier("ipsMatrix") Matrix matrix) {
        this.matrix = matrix;
    }

    @Override
    public String toString() {
        return "Monitor{size=" + size + "\", matrix=" + matrix + "}";
    }
}
