package com.cosmocats.controller;

import com.cosmocats.domain.Product;
import com.cosmocats.dto.ProductDTO;
import com.cosmocats.mapper.ProductMapper;
import com.cosmocats.service.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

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
        when(productService.getAll()).thenReturn(List.of(new Product(1L, "Galaxy Bar", 10.0, "FOOD")));
        when(productMapper.toDTO(any())).thenReturn(new ProductDTO());

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    void shouldCreateProduct_WhenValid() throws Exception {
        ProductDTO dto = new ProductDTO();
        dto.setName("Super Star");
        dto.setPrice(100.0);
        dto.setCategory("TOYS");

        Product product = new Product(1L, "Super Star", 100.0, "TOYS");

        when(productMapper.toEntity(any())).thenReturn(product);
        when(productService.save(any())).thenReturn(product);
        when(productMapper.toDTO(any())).thenReturn(dto);

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated());
    }

    @Test
    void shouldReturn400_WhenNameIsNotCosmic() throws Exception {
        ProductDTO dto = new ProductDTO();
        dto.setName("Simple Table");
        dto.setPrice(100.0);

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest());
    }
}