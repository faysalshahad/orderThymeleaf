package com.orderManagement.orderItemCustomer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.orderManagement.orderItemCustomer.entities.Item;

public interface ItemRepository extends JpaRepository<Item, Long> {}

