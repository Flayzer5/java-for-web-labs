package com.example.lab1;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("ipsMatrix")
public class Matrix {

    @Value("${matrix.type}")
    private String type;

    @Override
    public String toString() {
        return "Matrix{type='" + type + "'}";
    }
}
