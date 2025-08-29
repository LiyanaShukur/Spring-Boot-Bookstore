package etiqa.com.my.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import etiqa.com.my.model.Customers;
import etiqa.com.my.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class CustomerService {
	
	@Autowired
    private CustomerRepository customerRepository;
   // private final CustomerRepository customerRepository = null;
    
    public List<Customers> getAllCustomers() {
        //log.info("Fetching all customers");
        return customerRepository.findAll();
    }
    
    public Customers getCustomerById(Long id) {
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
    
    public Customers createCustomer(Customers customer) {
      //  log.info("Creating new customer: {}", customer);
        return customerRepository.save(customer);
    }
    
    public Customers updateCustomer(Long id, Customers customerDetails) {
        //log.info("Updating customer with id: {}", id);
        Customers customer = getCustomerById(id);
        
        
        customer.setFirstName(customerDetails.getFirstName());
        customer.setLastName(customerDetails.getLastName());
        customer.setOfficeEmail(customerDetails.getOfficeEmail());
        customer.setPersonalEmail(customerDetails.getPersonalEmail());
        customer.setFamilyMembers(customerDetails.getFamilyMembers());
        
        return customerRepository.save(customer);
    }
    
    public void deleteCustomer(Long id) {
        //log.info("Deleting customer with id: {}", id);
        Customers customer = getCustomerById(id);
        customerRepository.delete(customer);
    }
}