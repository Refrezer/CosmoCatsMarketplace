package com.cosmocats.service;

import com.cosmocats.domain.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProductServiceTest {

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService();
    }

    @Test
    void shouldSaveProduct() {
        Product product = new Product(null, "Space Milk", 15.0, "FOOD");

        Product saved = productService.save(product);

        assertNotNull(saved.getId());
        assertEquals("Space Milk", saved.getName());
    }

    @Test
    void shouldGetProductById() {
        Product saved = productService.save(new Product(null, "Star Cake", 20.0, "FOOD"));

        Product found = productService.getById(saved.getId());

        assertNotNull(found);
        assertEquals(saved.getId(), found.getId());
    }

    @Test
    void shouldReturnAllProducts() {
        productService.save(new Product(null, "A", 1.0, "X"));
        productService.save(new Product(null, "B", 2.0, "X"));

        List<Product> list = productService.getAll();

        assertEquals(2, list.size());
    }

    @Test
    void shouldDeleteProduct() {
        Product saved = productService.save(new Product(null, "Trash", 1.0, "X"));

        productService.delete(saved.getId());

        assertNull(productService.getById(saved.getId()));
    }
}