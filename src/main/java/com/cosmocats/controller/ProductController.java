package com.cosmocats.controller;

import com.cosmocats.domain.Product;
import com.cosmocats.dto.ProductDTO;
import com.cosmocats.mapper.ProductMapper;
import com.cosmocats.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final ProductMapper productMapper;

    @PostMapping
    public ResponseEntity<ProductDTO> create(@Valid @RequestBody ProductDTO dto) {
        // ВИПРАВЛЕННЯ ТУТ:
        // Ми більше не конвертуємо dto в entity вручну.
        // Ми передаємо DTO прямо в сервіс, а він там сам розбереться з категорією.
        Product saved = productService.save(dto);

        return new ResponseEntity<>(productMapper.toDTO(saved), HttpStatus.CREATED);
    }

    @GetMapping
    public List<ProductDTO> getAll() {
        return productService.getAll().stream()
                .map(productMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getOne(@PathVariable Long id) {
        Product p = productService.getById(id);
        if (p == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(productMapper.toDTO(p));
    }
}