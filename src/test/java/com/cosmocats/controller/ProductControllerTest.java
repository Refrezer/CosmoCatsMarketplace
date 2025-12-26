package com.cosmocats.controller;

import com.cosmocats.domain.Product;
import com.cosmocats.dto.ProductDTO;
import com.cosmocats.mapper.ProductMapper;
import com.cosmocats.service.ProductService; // ✅ Перевір, що цей імпорт є!
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @MockBean
    private ProductMapper productMapper;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldReturnAllProducts() throws Exception {
        Product product = new Product();
        product.setId(1L);
        product.setName("Galaxy Bar");
        product.setPrice(BigDecimal.valueOf(10.0));
        product.setDescription("Delicious space snack");

        when(productService.getAll()).thenReturn(List.of(product));
        when(productMapper.toDTO(any())).thenReturn(new ProductDTO());

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    void shouldCreateProduct_WhenValid() throws Exception {
        ProductDTO dto = new ProductDTO();
        dto.setName("Super Star");
        dto.setPrice(BigDecimal.valueOf(100.0));
        dto.setStockQuantity(5);
        dto.setCategoryId(1L);

        Product product = new Product();
        product.setId(1L);
        product.setName("Super Star");

        // ✅ ВИПРАВЛЕННЯ: вказуємо клас явно (ProductDTO.class), щоб уникнути помилки
        when(productService.save(any(ProductDTO.class))).thenReturn(product);
        when(productMapper.toDTO(any())).thenReturn(dto);

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated());
    }

    @Test
    void shouldReturn400_WhenNameIsEmpty() throws Exception {
        ProductDTO dto = new ProductDTO();
        dto.setName("");
        dto.setPrice(BigDecimal.valueOf(100.0));

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest());
    }
}