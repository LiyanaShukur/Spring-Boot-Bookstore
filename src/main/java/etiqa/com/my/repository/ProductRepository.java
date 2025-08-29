package etiqa.com.my.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import etiqa.com.my.model.Product;



@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByBookTitleContaining(String title);
    List<Product> findByBookPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
}