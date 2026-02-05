package com.demo.model;

public class Electronics implements Product {

    @Override
    public double price() {
        return 1000;
    }

    @Override
    public String name() {
        return "Electronics";
    }
}
