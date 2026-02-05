package com.demo.composite;

import com.demo.model.Product;

public class CartItem implements CartComponent {

    private final Product product;

    public CartItem(Product product) {
        this.product = product;
    }

    public double totalPrice() {
        return product.price();
    }
}
