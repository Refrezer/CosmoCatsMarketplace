package com.cosmocats.dto;

import com.cosmocats.validation.CosmicWordCheck;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ProductDTO {

    @NotNull
    @Size(min = 3, max = 50)
    @CosmicWordCheck
    private String name;

    @NotNull
    @Positive(message = "Price must be greater than 0")
    private Double price;

    private String category;
}