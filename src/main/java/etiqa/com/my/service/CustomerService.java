package etiqa.com.my.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import etiqa.com.my.model.Customers;
import etiqa.com.my.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
@CacheConfig(cacheNames = "customers")  // ← Configures cache for this service
public class CustomerService {
	
    private static final Logger log = LoggerFactory.getLogger(CustomerService.class);

	@Autowired
    private CustomerRepository customerRepository;
   // private final CustomerRepository customerRepository = null;
    
    public List<Customers> getAllCustomers() {
        log.info("Fetching all customers");
        return customerRepository.findAll();
    }

    
    
    @Cacheable(key = "#id")  // ← Caches the result
    public Customers getCustomerById(Long id) {
        log.info(" Database call - Fetching customer with id: {}", id);

        Optional<Customers> customer = customerRepository.findById(id);
        if (customer.isPresent()) {
            return customer.get();
        } else {
        	throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, 
                    "Customer not found with id: " + id
                );        }
    }
    /*public Customers getCustomerById(Long id) {
       // log.info("Fetching customer with id: {}", id);
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
    }*/
    @CacheEvict(allEntries = true)  // ← Clears entire cache when adding new customer
    public Customers createCustomer(Customers customer) {
      log.info("Creating new customer: {}", customer);
        return customerRepository.save(customer);
    }
    
    @CachePut(key = "#id")  // ← Updates the cache with new data
    public Customers updateCustomer(Long id, Customers customerDetails) {
        log.info("Updating customer with id: {}", id);
        Customers customer = getCustomerById(id);
        
        
        customer.setFirstName(customerDetails.getFirstName());
        customer.setLastName(customerDetails.getLastName());
        customer.setOfficeEmail(customerDetails.getOfficeEmail());
        customer.setPersonalEmail(customerDetails.getPersonalEmail());
        customer.setFamilyMembers(customerDetails.getFamilyMembers());
        
        return customerRepository.save(customer);
    }
    
    @CacheEvict(key = "#id") 
    public void deleteCustomer(Long id) {
        //log.info("Deleting customer with id: {}", id);
        Customers customer = getCustomerById(id);
        customerRepository.delete(customer);
    }
}