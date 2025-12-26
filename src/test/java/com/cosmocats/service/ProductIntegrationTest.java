package com.cosmocats.service; // <-- ВАЖНО: должно совпадать с папкой

import com.cosmocats.AbstractIntegrationTest;
import com.cosmocats.domain.Product;
import com.cosmocats.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

// Наследуемся от AbstractIntegrationTest, чтобы не копировать настройки БД
class ProductIntegrationTest extends AbstractIntegrationTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void connectionEstablished() {
        // Просто проверяем, что контекст поднялся и репозиторий виден
        assertThat(productRepository).isNotNull();
    }

    @Test
    void shouldSaveAndRetrieveProduct() {
        // 1. Создаем товар
        Product product = new Product();
        product.setName("Integration Test Bar");
        product.setPrice(BigDecimal.valueOf(55.55));
        product.setDescription("Test description");
        product.setStockQuantity(100);

        // 2. Сохраняем
        productRepository.save(product);

        // 3. Достаем
        List<Product> products = productRepository.findAll();

        // 4. Проверяем
        assertThat(products).isNotEmpty();
        Product savedProduct = products.stream()
                .filter(p -> p.getName().equals("Integration Test Bar"))
                .findFirst()
                .orElseThrow();

        assertThat(savedProduct.getPrice()).isEqualByComparingTo(BigDecimal.valueOf(55.55));
    }
}