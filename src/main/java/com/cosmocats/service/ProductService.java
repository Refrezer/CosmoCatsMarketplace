package com.cosmocats.service;

import com.cosmocats.domain.Category;
import com.cosmocats.domain.Product;
import com.cosmocats.dto.ProductDTO;
import com.cosmocats.mapper.ProductMapper;
import com.cosmocats.repository.CategoryRepository;
import com.cosmocats.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    @Transactional(readOnly = true)
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    // 👇 Ось цей метод, який губився
    @Transactional(readOnly = true)
    public Product getById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    @Transactional
    public Product save(ProductDTO dto) {
        Product product = productMapper.toEntity(dto);

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new EntityNotFoundException("Category not found with id: " + dto.getCategoryId()));

        product.setCategory(category);

        return productRepository.save(product);
    }

    // Метод save для чистого entity (може знадобитися для тестів)
    @Transactional
    public Product save(Product product) {
        return productRepository.save(product);
    }

    @Transactional
    public void delete(Long id) {
        productRepository.deleteById(id);
    }
}