package com.cosmocats.mapper;

import com.cosmocats.domain.Product;
import com.cosmocats.dto.ProductDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    // Entity -> DTO: Беремо ID з об'єкта category
    @Mapping(source = "category.id", target = "categoryId")
    ProductDTO toDTO(Product product);

    // DTO -> Entity: Ігноруємо category, бо ми встановимо її вручну в Сервісі
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "id", ignore = true)
    Product toEntity(ProductDTO dto);
}