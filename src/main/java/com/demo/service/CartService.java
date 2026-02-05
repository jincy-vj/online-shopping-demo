package com.demo.service;

import com.demo.composite.CartComponent;
import com.demo.composite.CartItem;
import com.demo.composite.ShoppingCart;
import com.demo.model.Product;
import org.springframework.stereotype.Service;

@Service
public class CartService {

    private final ShoppingCart cart = new ShoppingCart();

    public void addProduct(Product product) {
        cart.addItem(new CartItem(product));
    }

    public CartComponent getCart() {
        return cart;
    }

    public void clear() {
        cart.clear();
    }

}
