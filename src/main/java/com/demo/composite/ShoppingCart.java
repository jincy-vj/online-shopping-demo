package com.demo.composite;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart implements CartComponent {

    private final List<CartComponent> items = new ArrayList<>();

    public void addItem(CartComponent item) {

        items.add(item);
    }

    public void clear() {
        items.clear();
    }

    public double totalPrice() {

        return items.stream()
                .mapToDouble(CartComponent::totalPrice)
                .sum();
    }
}
