package com.orderManagement.orderItemCustomer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.orderManagement.orderItemCustomer.entities.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {}
