package com.cosmocats.mapper;

import com.cosmocats.domain.Product;
import com.cosmocats.dto.ProductDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

// 👇 ОСЬ ЦЕЙ РЯДОК НАЙВАЖЛИВІШИЙ!
@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductDTO toDTO(Product product);

    @Mapping(target = "id", ignore = true)
    Product toEntity(ProductDTO dto);
}