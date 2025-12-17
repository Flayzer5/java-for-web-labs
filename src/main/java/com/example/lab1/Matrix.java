package com.example.lab1;

public class Matrix {
    private String type;

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "Matrix{type='" + type + "'}";
    }
}
