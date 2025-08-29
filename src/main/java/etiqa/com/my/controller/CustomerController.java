package etiqa.com.my.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import etiqa.com.my.model.Customers;
import etiqa.com.my.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@Slf4j


public class CustomerController {
   
	@Autowired
    private CustomerService customerService;
	//private final CustomerService customerService ;
    
    @GetMapping
    public ResponseEntity<List<Customers>> getAllCustomers() {
       // log.info("GET /api/customers request received");
        List<Customers> customers = customerService.getAllCustomers();
        return ResponseEntity.ok(customers);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Customers> getCustomerById(@PathVariable Long id) {
       // log.info("GET /api/customers/{} request received", id);
        Customers customer = customerService.getCustomerById(id);
        return ResponseEntity.ok(customer);
    }
    
    @PostMapping
    public ResponseEntity<Customers> createCustomer(@Valid @RequestBody Customers customers) {
       // log.info("POST /api/customers request received with body: {}", customers);
        Customers createdCustomer = customerService.createCustomer(customers);
        return new ResponseEntity<>(createdCustomer, HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Customers> updateCustomer(@PathVariable Long id, @Valid @RequestBody Customers customerDetails) {
       // log.info("PUT /api/customers/{} request received with body: {}", id, customerDetails);
        Customers updatedCustomer = customerService.updateCustomer(id, customerDetails);
        return ResponseEntity.ok(updatedCustomer);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable Long id) {
        //log.info("DELETE /api/customers/{} request received", id);
        customerService.deleteCustomer(id);
        return ResponseEntity.ok().build();
    }
}
