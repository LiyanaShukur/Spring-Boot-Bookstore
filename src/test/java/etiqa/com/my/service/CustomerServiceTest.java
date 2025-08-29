package etiqa.com.my.service;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import etiqa.com.my.model.Customers;
import etiqa.com.my.repository.CustomerRepository;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerService customerService;

    @Test
    void testGetAllCustomers() {
        // Test implementation
        Customers customer = new Customers();
        customer.setFirstName("John");
        when(customerRepository.findAll()).thenReturn(Arrays.asList(customer));
        
        List<Customers> result = customerService.getAllCustomers();
        
        assertEquals(1, result.size());
        assertEquals("John", result.get(0).getFirstName());
    }
}
