package com.orderManagement.orderItemCustomer.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.orderManagement.orderItemCustomer.entities.Customer;
import com.orderManagement.orderItemCustomer.repositories.CustomerRepository;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    public List<Customer> getAll() { return customerRepository.findAll(); }
    public void save(Customer customer) { customerRepository.save(customer); }
    public void delete(Long id) { customerRepository.deleteById(id); }
    public Customer getById(Long id) {
        return customerRepository.findById(id).orElse(null);
    }
}
