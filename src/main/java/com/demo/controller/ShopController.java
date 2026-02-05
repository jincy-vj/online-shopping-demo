package com.demo.controller;

import com.demo.factory.ProductFactory;
import com.demo.service.PlaceOrderCommand;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/shop")
public class ShopController {

    private final ProductFactory factory;
    private final PlaceOrderCommand command;

    public ShopController(ProductFactory factory, PlaceOrderCommand command) {
        this.factory = factory;
        this.command = command;
    }

    @GetMapping("/order")
    public String placeOrder() {
        command.execute();
        return "Order placed successfully";
    }
}
