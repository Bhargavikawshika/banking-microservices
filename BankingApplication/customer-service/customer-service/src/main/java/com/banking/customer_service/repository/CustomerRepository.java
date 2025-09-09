package com.banking.customer_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.banking.customer_service.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
	
}
