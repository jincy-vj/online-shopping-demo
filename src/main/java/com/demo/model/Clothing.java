package com.demo.model;

public class Clothing implements Product {

    @Override
    public double price() {
        return 500;
    }

    @Override
    public String name() {
        return "Clothing";
    }
}
