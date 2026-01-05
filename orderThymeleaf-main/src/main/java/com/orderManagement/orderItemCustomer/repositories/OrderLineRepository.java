package com.orderManagement.orderItemCustomer.repositories;

import com.orderManagement.orderItemCustomer.entities.OrderLine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderLineRepository  extends JpaRepository<OrderLine,Long> {
    List<OrderLine> getAllOrderLinesByOrderHeaderId(Long orderHeaderId);
}
