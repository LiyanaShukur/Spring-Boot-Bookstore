package etiqa.com.my.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import etiqa.com.my.model.Product;
import etiqa.com.my.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
@CacheConfig(cacheNames = "products") // Default cache for this service
public class ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductService.class);

	
    @Autowired
    private ProductRepository productRepository;
    
    

   // @Cacheable(key = "'all'") // Special key for all products
    public List<Product> getAllProducts() {
        log.info("Database call - Fetching all products");
        return productRepository.findAll();
    }

    
    @Cacheable(key = "#id")
    public Product getProductById(Long id) {
        log.info(" Database call - Fetching product with id: {}", id);
        Optional<Product> product = productRepository.findById(id);
        if (product.isPresent()) {
            return product.get();
        } else {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, 
                "Product not found with id: " + id
            );
        }
    }

    @Caching(evict = {
            @CacheEvict(key = "'all'"), // Clear the "all products" cache
            @CacheEvict(key = "#result.id", condition = "#result != null") // Clear cache for this specific product
        })
    public Product createProduct(Product product) {
        log.info("Creating new product: {}", product);
        
        // Validate product data before saving
        validateProduct(product);
        
        return productRepository.save(product);
    }

    @Caching(
            evict = {
                @CacheEvict(key = "'all'") // Clear all products cache
            },
            put = {
                @CachePut(key = "#id") // Update cache for this specific product
            })
    public Product updateProduct(Long id, Product productDetails) {
        log.info("Updating product with id: {}", id);
        
        Product product = getProductById(id);
        
        // Validate product data before updating
        validateProduct(productDetails);
        
        product.setBookTitle(productDetails.getBookTitle());
        product.setBookPrice(productDetails.getBookPrice());
        product.setBookQuantity(productDetails.getBookQuantity());
        
        return productRepository.save(product);
    }

           @Caching(evict = {
                    @CacheEvict(key = "#id"), // Remove this specific product from cache
                    @CacheEvict(key = "'all'") // Clear all products cache
                })
    public void deleteProduct(Long id) {
        log.info("Deleting product with id: {}", id);
        Product product = getProductById(id);
        productRepository.delete(product);
    }
            
    @CacheEvict(allEntries = true)
    private void validateProduct(Product product) {
        if (product.getBookTitle() == null || product.getBookTitle().trim().isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, 
                "Book title is required"
            );
        }
        
        if (product.getBookPrice() == null || product.getBookPrice().compareTo(BigDecimal.ZERO) < 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, 
                "Book price must be a positive value"
            );
        }
        
        if (product.getBookQuantity() == null || product.getBookQuantity() < 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, 
                "Book quantity cannot be negative"
            );
        }
    }
}