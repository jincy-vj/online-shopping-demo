package com.demo.factory;

import com.demo.model.Product;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ProductFactoryTest {

    @Test
    void shouldCreateProduct() {
        ProductFactory factory = new ProductFactory();

        Product product = factory.createProduct("clothing");

        assertNotNull(product);
        assertEquals(500, product.price());
    }

}
