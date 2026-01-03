package com.orderManagement.orderItemCustomer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.orderManagement.orderItemCustomer.entities.OrderHeader;

public interface OrderHeaderRepository extends JpaRepository<OrderHeader, Long> {}
