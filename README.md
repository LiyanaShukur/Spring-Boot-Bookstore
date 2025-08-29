# **Bookstore Management API**

Spring Boot application for managing customers and products with RESTful APIs.

## **🏗️ Architecture**
text
```
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── bookstore/
│   │           ├── controller/     # REST controllers
│   │           ├── service/        # Business logic layer
│   │           ├── repository/     # Data access layer
│   │           ├── model/          # Entity classes
│   │           └── config/         # Configuration classes
│   └── resources/
│       ├── application.properties  # Application configuration
│       └── logback-spring.xml     # Logging configuration
```
## **🚀 Quick Start**

### 1. Clone & Run

bash
```
git clone https://github.com/LiyanaShukur/Spring-Boot-Bookstore.git
cd Spring-Boot-Bookstore
mvn spring-boot:run
```

###  2. Access APIs

* Application: http://localhost:8080
* Swagger UI: http://localhost:8080/swagger-ui.html
* API Docs: http://localhost:8080/v3/api-docs

## **📋 API Endpoints**

### Customers
* POST /api/customers - Create customer
* GET /api/customers - Get all customers
* GET /api/customers/{id} - Get customer by ID
* PUT /api/customers/{id} - Update customer
* DELETE /api/customers/{id} - Delete customer

### Products
* POST /api/products - Create product
* GET /api/products - Get all products
* GET /api/products/{id} - Get product by ID
* PUT /api/products/{id} - Update product
* DELETE /api/products/{id} - Delete product

## **🛠️ Technologies**

* Java 17 + Spring Boot 3.3.x
* MySQL/PostgreSQL/Oracle Database
* Swagger for API documentation
* GitHub Actions for CI/CD
* Maven for dependency management

## **📦 Entity Models**

### Customer
java
```
@Entity
@Table(name = "customers")
public class Customers {
    private Long id;
    private String firstName;
    private String lastName;
    private String officeEmail;
    private String personalEmail;
    private List<String> familyMembers = new ArrayList<>();
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

```

### Product
java

```
@Entity
@Table(name = "products")
public class Product {
    private Long id;
    private String bookTitle;
    private BigDecimal bookPrice;
    private Integer bookQuantity;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
```
## **📊 Database Schema**

### Customers Table
sql
```
CREATE TABLE `customers` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `first_name` varchar(255) COLLATE utf8mb4_bin NOT NULL,
  `last_name` varchar(255) COLLATE utf8mb4_bin NOT NULL,
  `office_email` varchar(255) COLLATE utf8mb4_bin DEFAULT NULL,
  `personal_email` varchar(255) COLLATE utf8mb4_bin DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin
```

### Customer Family Members Table
sql
```
CREATE TABLE `customer_family_members` (
  `customer_id` bigint NOT NULL,
  `family_member` varchar(255) COLLATE utf8mb4_bin DEFAULT NULL,
  KEY `FK9rh185j9f7a0sc0oq241emm9g` (`customer_id`),
  CONSTRAINT `FK9rh185j9f7a0sc0oq241emm9g` FOREIGN KEY (`customer_id`) REFERENCES `customers` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin
```

### Products Table

sql
```
CREATE TABLE `products` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `book_price` decimal(38,2) NOT NULL,
  `book_quantity` int DEFAULT NULL,
  `book_title` varchar(255) COLLATE utf8mb4_bin DEFAULT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin
```

## **⚙️ Configuration**
1. Update application.properties with your database settings
2. Application auto-creates tables on startup
3. Swagger available at /swagger-ui.html

## **✅ Features**

* RESTful JSON APIs
* Proper logging with logback
* Error handling & validation
* Automated testing via GitHub Actions
* API documentation with Swagger
* Hazelcast Caching - Distributed caching for customers (50min TTL) and products (30min TTL)


#### Developer:  Nur Liyana Abd Shukur
#### Repository: https://github.com/LiyanaShukur/Spring-Boot-Bookstore
