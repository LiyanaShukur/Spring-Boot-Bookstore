package etiqa.com.my.service;


import etiqa.com.my.model.Product;
import etiqa.com.my.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void testGetAllProducts() {
        Product product = new Product();
        product.setBookTitle("Java Programming");
        product.setBookPrice(new BigDecimal("49.99"));
        when(productRepository.findAll()).thenReturn(Arrays.asList(product));
        
        List<Product> result = productService.getAllProducts();
        
        assertEquals(1, result.size());
        assertEquals("Java Programming", result.get(0).getBookTitle());
    }

    @Test
    
    void testGetProductById() {
        Product product = new Product();
        product.setId(1L);
        product.setBookTitle("Spring Boot Guide");
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        
        Product result = productService.getProductById(1L);
        
        assertNotNull(result);
        assertEquals("Spring Boot Guide", result.getBookTitle());
    }

    @Test
    void testCreateProduct() {
        Product product = new Product();
        product.setBookTitle("New Book");
        product.setBookPrice(new BigDecimal("29.99"));
        when(productRepository.save(product)).thenReturn(product);
        
        Product result = productService.createProduct(product);
        
        assertNotNull(result);
        assertEquals("New Book", result.getBookTitle());
    }

    @Test
    void testUpdateProduct() {
        Product existingProduct = new Product();
        existingProduct.setId(1L);
        existingProduct.setBookTitle("Old Title");
        
        Product updatedProduct = new Product();
        updatedProduct.setBookTitle("Updated Title");
        updatedProduct.setBookPrice(new BigDecimal("39.99"));
        
        when(productRepository.findById(1L)).thenReturn(Optional.of(existingProduct));
        when(productRepository.save(any(Product.class))).thenReturn(updatedProduct);
        
        Product result = productService.updateProduct(1L, updatedProduct);
        
        assertEquals("Updated Title", result.getBookTitle());
    }

    @Test
    void testDeleteProduct() {
        doNothing().when(productRepository).deleteById(1L);
        
        productService.deleteProduct(1L);
        
        verify(productRepository, times(1)).deleteById(1L);
    }
}
