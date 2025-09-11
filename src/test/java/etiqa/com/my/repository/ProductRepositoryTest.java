package etiqa.com.my.repository;


import etiqa.com.my.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.Optional;


import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void testSaveAndFindProduct() {
        Product product = new Product();
        product.setBookTitle("Test Book");
        product.setBookPrice(new BigDecimal("19.99"));
        product.setBookQuantity(10);
        
        Product saved = productRepository.save(product);
        Optional<Product> found = productRepository.findById(saved.getId());
        
        assertTrue(found.isPresent());
        assertEquals("Test Book", found.get().getBookTitle());
    }

    @Test
    void testDeleteProduct() {
        Product product = new Product();
        product.setBookTitle("To Delete");
        product.setBookPrice(new BigDecimal("9.99"));
        
        Product saved = productRepository.save(product);
        productRepository.deleteById(saved.getId());
        
        Optional<Product> found = productRepository.findById(saved.getId());
        assertFalse(found.isPresent());
    }
}
