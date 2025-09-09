package com.banking.customer_service.service;

import java.util.List;
import java.util.Optional;

import com.banking.customer_service.entity.Customer;

public interface CustomerService {
    Customer createCustomer(Customer customer);
    Optional<Customer> getCustomer(Long id);
    List<Customer> getAllCustomers();
    void deleteCustomer(Long id);
    Object getAccountsForCustomer(Long customerId);
}
