package com.project.simplewebapp.serviceTests;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.simplewebapp.controller.ProductController;
import com.project.simplewebapp.dto.ProductDTO;
import com.project.simplewebapp.entity.ProductEntity;
import com.project.simplewebapp.service.ProductService;

@WebMvcTest(ProductController.class)
public class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ProductService productService;

    @Test
    @DisplayName("GET /products - should return all products")
    void testGetAllProducts() throws Exception {
        ProductEntity product1 = new ProductEntity();
        product1.setProductId(1);
        product1.setName("Pen");
        product1.setPriceRange(50);

        ProductEntity product2 = new ProductEntity();
        product2.setProductId(2);
        product2.setName("Notebook");
        product2.setPriceRange(100);

        List<ProductEntity> mockProducts = List.of(product1, product2);

        when(productService.getAllProducts()).thenReturn(mockProducts);

        mockMvc.perform(get("/products"))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(mockProducts)));
    }

    @Test
    @DisplayName("GET /products/{id} - should return a product")
    void testGetProductById() throws Exception {
        ProductEntity product = new ProductEntity();
        product.setProductId(1);
        product.setName("Pen");
        product.setPriceRange(50);

        when(productService.getProductById(1)).thenReturn(product);

        mockMvc.perform(get("/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.productId").value(1))
                .andExpect(jsonPath("$.name").value("Pen"))
                .andExpect(jsonPath("$.priceRange").value(50));
    }

    @Test
    @DisplayName("POST /products - should add a product")
    void testAddProduct() throws Exception {
        ProductDTO dto = new ProductDTO();
        dto.setName("Mobile");
        dto.setPrice(15000.0);

        when(productService.addProduct(any(ProductDTO.class)))
                .thenReturn("product created successfully.");

        mockMvc.perform(post("/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(content().string("product created successfully."));
    }

    @Test
    @DisplayName("PUT /products/{id} - should update product")
    void testUpdateProduct() throws Exception {
        ProductDTO dto = new ProductDTO();
        dto.setName("Updated Laptop");
        dto.setPrice(500000.0);

        ProductEntity dummy = new ProductEntity();
        dummy.setProductId(1);
        dummy.setName("Updated Laptop");
        dummy.setPriceRange(500000);

        when(productService.updateProduct(any(ProductDTO.class), eq(1)))
                .thenReturn(dummy);

        mockMvc.perform(put("/products/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isAccepted())
                .andExpect(content().string("product updated successfully."));
    }

    @Test
    @DisplayName("DELETE /products/{id} - should delete product")
    void testDeleteProduct() throws Exception {
        doNothing().when(productService).deleteProduct(1);

        mockMvc.perform(delete("/products/1"))
                .andExpect(status().isNoContent())
                .andExpect(content().string("product deleted successfully."));
    }
}
