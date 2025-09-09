package com.banking.customer_service.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.banking.customer_service.entity.Customer;
import com.banking.customer_service.repository.CustomerRepository;
import com.banking.customer_service.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final WebClient.Builder webClientBuilder;

    public CustomerServiceImpl(CustomerRepository customerRepository,
            WebClient.Builder webClientBuilder) {
    		this.customerRepository = customerRepository;
    		this.webClientBuilder = webClientBuilder;
    }

    @Override
    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public Optional<Customer> getCustomer(Long id) {
        return customerRepository.findById(id);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }
    
    // New method: Fetch accounts of a customer via API Gateway
    public Object getAccountsForCustomer(Long customerId) {
        return webClientBuilder.build()
                .get()
                .uri("http://ACCOUNT-SERVICE/api/accounts/customer/" + customerId)
                .retrieve()
                .bodyToFlux(Object.class) // You can map to Account DTO
                .collectList()
                .block();
    }
}