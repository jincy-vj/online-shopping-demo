package com.demo.factory;

import com.demo.model.Clothing;
import com.demo.model.Electronics;
import com.demo.model.Product;
import org.springframework.stereotype.Service;

@Service
public class ProductFactory {

    public Product createProduct(String type) {
        return switch (type.toLowerCase()) {
            case "electronics" -> new Electronics();
            case "clothing" -> new Clothing();
            default -> throw new IllegalArgumentException("Unknown product");
        };
    }

}
