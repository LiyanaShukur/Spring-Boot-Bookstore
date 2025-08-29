package etiqa.com.my.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import etiqa.com.my.model.Product;
import etiqa.com.my.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    
    public List<Product> getAllProducts() {
        //log.info("Fetching all products");
        return productRepository.findAll();
    }

    
    
    public Product getProductById(Long id) {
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

    
    public Product createProduct(Product product) {
        //log.info("Creating new product: {}", product);
        
        // Validate product data before saving
        validateProduct(product);
        
        return productRepository.save(product);
    }

    
    public Product updateProduct(Long id, Product productDetails) {
        //log.info("Updating product with id: {}", id);
        
        Product product = getProductById(id);
        
        // Validate product data before updating
        validateProduct(productDetails);
        
        product.setBookTitle(productDetails.getBookTitle());
        product.setBookPrice(productDetails.getBookPrice());
        product.setBookQuantity(productDetails.getBookQuantity());
        
        return productRepository.save(product);
    }

    
    public void deleteProduct(Long id) {
       // log.info("Deleting product with id: {}", id);
        Product product = getProductById(id);
        productRepository.delete(product);
    }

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