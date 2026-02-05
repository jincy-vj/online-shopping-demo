package com.demo.decorator;

import com.demo.composite.CartComponent;

public class DiscountDecorator implements CartComponent {

    private final CartComponent cartComponent;

    public DiscountDecorator(CartComponent cartComponent) {
        this.cartComponent = cartComponent;
    }

    public double totalPrice() {
        return cartComponent.totalPrice() * 0.9; // 10% discount
    }
}
