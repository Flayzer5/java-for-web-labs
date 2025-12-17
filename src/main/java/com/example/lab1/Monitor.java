package com.example.lab1;

public class Monitor {
    private Matrix matrix;
    private int size;

    public Monitor(Matrix matrix, int size) {
        this.matrix = matrix;
        this.size = size;
    }

    @Override
    public String toString() {
        return "Monitor{size=" + size + "\", matrix=" + matrix + "}";
    }
}
