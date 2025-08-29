package etiqa.com.my.controller;


import etiqa.com.my.model.Product;
import etiqa.com.my.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
public class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @Test
    void testGetAllProducts() throws Exception {
        Product product = new Product();
        product.setBookTitle("Test Book");
        when(productService.getAllProducts()).thenReturn(Arrays.asList(product));
        
        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].bookTitle").value("Test Book"));
    }

    @Test
    
    void testGetProductById() throws Exception {
        Product product = new Product();
        product.setId(1L);
        product.setBookTitle("Spring Guide");
        when(productService.getProductById(1L)).thenReturn(product);   
        
        mockMvc.perform(get("/api/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.bookTitle").value("Spring Guide"));
    }

    @Test
    void testCreateProduct() throws Exception {
        Product product = new Product();
        product.setId(1L);
        product.setBookTitle("New Book");
        when(productService.createProduct(any(Product.class))).thenReturn(product);
        
        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"bookTitle\":\"New Book\",\"bookPrice\":29.99}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.bookTitle").value("New Book"));
    }
}