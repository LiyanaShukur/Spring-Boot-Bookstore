package etiqa.com.my.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;


@Entity
@Table(name = "products")
//@Getter
//@Setter
//@NoArgsConstructor 
//@AllArgsConstructor
public class Product {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;
 
 @Column(name = "book_title", nullable = false)
 private String bookTitle;
 
 @Column(name = "book_price", nullable = false)
 private BigDecimal bookPrice;
 
 @Column(name = "book_quantity", nullable = false)
 private Integer bookQuantity;
 
 @CreationTimestamp
 private LocalDateTime createdAt;
 
 @UpdateTimestamp
 private LocalDateTime updatedAt;
 

 public Product() {
 }

 public Product(String bookTitle, BigDecimal bookPrice, Integer bookQuantity) {
     this.bookTitle = bookTitle;
     this.bookPrice = bookPrice;
     this.bookQuantity = bookQuantity;
 }

 // -------------- MANUAL GETTERS AND SETTERS --------------
 public Long getId() {
     return id;
 }

 public void setId(Long id) {
     this.id = id;
 }

 public String getBookTitle() {
     return bookTitle;
 }

 public void setBookTitle(String bookTitle) {
     this.bookTitle = bookTitle;
 }

 public BigDecimal getBookPrice() {
     return bookPrice;
 }

 public void setBookPrice(BigDecimal bookPrice) {
     this.bookPrice = bookPrice;
 }

 public Integer getBookQuantity() {
     return bookQuantity;
 }

 public void setBookQuantity(Integer bookQuantity) {
     this.bookQuantity = bookQuantity;
 }

 public LocalDateTime getCreatedAt() {
     return createdAt;
 }

 public void setCreatedAt(LocalDateTime createdAt) {
     this.createdAt = createdAt;
 }

 public LocalDateTime getUpdatedAt() {
     return updatedAt;
 }

 public void setUpdatedAt(LocalDateTime updatedAt) {
     this.updatedAt = updatedAt;
 }
}