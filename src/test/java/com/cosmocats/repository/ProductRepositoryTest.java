package com.cosmocats.repository;

import com.cosmocats.AbstractIntegrationTest;
import com.cosmocats.domain.Category;
import com.cosmocats.domain.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

// Ми успадковуємось від AbstractIntegrationTest, щоб піднявся Docker
class ProductRepositoryTest extends AbstractIntegrationTest {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    @Transactional
    void shouldSaveAndFindProduct() {
        // 1. Створюємо категорію
        Category category = new Category();
        category.setName("Space Food");
        categoryRepository.save(category);

        // 2. Створюємо продукт
        Product product = new Product();
        product.setName("Mars Bar");
        product.setPrice(BigDecimal.valueOf(10.0));
        product.setCategory(category);

        // 3. Зберігаємо
        productRepository.save(product);

        // 4. Перевіряємо, чи зберігся він у базі
        List<Product> products = productRepository.findAll();

        assertThat(products).hasSize(1);
        assertThat(products.get(0).getName()).isEqualTo("Mars Bar");
    }
}