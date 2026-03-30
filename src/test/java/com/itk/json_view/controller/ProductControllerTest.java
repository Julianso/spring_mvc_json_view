package com.itk.json_view.controller;

import com.itk.json_view.common.helpers.JsonHelper;
import com.itk.json_view.entity.Product;
import com.itk.json_view.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.math.BigDecimal;
import java.util.Arrays;

public class ProductControllerTest {

    @Mock
    private ProductService productService;

    @InjectMocks
    private ProductController productController;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(productController).build();
    }

    @Test
    void getAllProducts_shouldReturnListJson() throws Exception {

        Product product1 = new Product(1L, "Product 1", "Description 1", BigDecimal.valueOf(10), 10);
        Product product2 = new Product(2L, "Product 2", "Description 2", BigDecimal.valueOf(20), 20);
        Product product3 = new Product(2L, "Product 3", "Description 3", BigDecimal.valueOf(30), 30);

        when(productService.findAll()).thenReturn(Arrays.asList(product1, product2, product3));

        mockMvc.perform(get("/api/v1/products"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0]").value(JsonHelper.toJson(product1)))
                .andExpect(jsonPath("$[1]").value(JsonHelper.toJson(product2)))
                .andExpect(jsonPath("$[2]").value(JsonHelper.toJson(product3)));

        verify(productService, times(1)).findAll();
    }

    @Test
    void getProductById_shouldReturnProductJson() throws Exception {
        Product product = new Product(1L, "Product 1", "Description 1", BigDecimal.valueOf(10), 10);
        when(productService.findById(1L)).thenReturn(product);

        mockMvc.perform(get("/api/v1/products/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().json(JsonHelper.toJson(product)));

        verify(productService, times(1)).findById(1L);
    }

    @Test
    void createProduct_shouldReturnCreatedProductJson() throws Exception {
        Product product = new Product(1L, "Product 1", "Description 1", BigDecimal.valueOf(10), 10);
        when(productService.create(any(Product.class))).thenReturn(product);

        mockMvc.perform(post("/api/v1/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(JsonHelper.toJson(product)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().json(JsonHelper.toJson(product)));

        verify(productService, times(1)).create(any(Product.class));
    }

    @Test
    void updateProduct_shouldReturnUpdatedProductJson() throws Exception {
        Product productDetails = new Product(1L, "Updated title",
                "Updated description", BigDecimal.valueOf(10), 5);
        when(productService.update(eq(1L), any(Product.class))).thenReturn(productDetails);

        mockMvc.perform(put("/api/v1/products/{id}", 1L)
                .contentType(MediaType.APPLICATION_JSON)
                .content(JsonHelper.toJson(productDetails)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().json(JsonHelper.toJson(productDetails)));

        verify(productService, times(1)).update(eq(1L), any(Product.class));
    }

    @Test
    void deleteProduct_shouldReturnOkStatus() throws Exception {

        doNothing().when(productService).delete(1L);

        mockMvc.perform(delete("/api/v1/products/{id}", 1L)).andExpect(status().isOk());

        verify(productService, times(1)).delete(1L);
    }
}