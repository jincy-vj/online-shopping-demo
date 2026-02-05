package com.demo.controller;

import com.demo.factory.ProductFactory;
import com.demo.model.Product;
import com.demo.service.CartService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;
    private final ProductFactory factory;

    public CartController(CartService cartService, ProductFactory factory) {
        this.cartService = cartService;
        this.factory = factory;
    }

    @PostMapping("/add/{type}")
    public String addToCart(@PathVariable String type) {
        Product product = factory.createProduct(type);
        cartService.addProduct(product);
        return type + " added to cart";
    }
}
