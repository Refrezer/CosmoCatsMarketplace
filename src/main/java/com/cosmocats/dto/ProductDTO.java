package com.cosmocats.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data; // Переконайтеся, що є ця анотація

import java.math.BigDecimal;

@Data // Генерує геттери та сеттери автоматично
public class ProductDTO {

    private Long id;

    @NotBlank(message = "Name cannot be empty")
    private String name;

    private String description; // <-- ПЕРЕВІРТЕ, ЧИ Є ЦЕ ПОЛЕ

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")
    private BigDecimal price;

    private Integer stockQuantity; // <-- ПЕРЕВІРТЕ, ЧИ Є ЦЕ ПОЛЕ

    @NotNull(message = "Category ID is required")
    private Long categoryId;
}