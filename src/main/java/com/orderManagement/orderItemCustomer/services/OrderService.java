package com.orderManagement.orderItemCustomer.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.orderManagement.orderItemCustomer.entities.Customer;
import com.orderManagement.orderItemCustomer.entities.Item;
import com.orderManagement.orderItemCustomer.entities.OrderHeader;
import com.orderManagement.orderItemCustomer.entities.OrderLine;
import com.orderManagement.orderItemCustomer.repositories.CustomerRepository;
import com.orderManagement.orderItemCustomer.repositories.ItemRepository;
import com.orderManagement.orderItemCustomer.repositories.OrderHeaderRepository;

import jakarta.transaction.Transactional;

@Service
public class OrderService {

    @Autowired
    private OrderHeaderRepository orderRepository;
    @Autowired
    private ItemRepository itemRepository;
    @Autowired
    private CustomerRepository customerRepository;

    @Transactional // Ensures either everything saves or nothing saves if there's an error
    public OrderHeader placeOrder(Long customerId, List<OrderLine> lines) {
        // 1. Find the customer
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        // 2. Create the Header
        OrderHeader header = new OrderHeader();
        header.setCustomer(customer);
        header.setOrderDate(LocalDateTime.now());

        for (OrderLine line : lines) {
            // 3. Check and Update Stock for each item
            Item item = itemRepository.findById(line.getItem().getId())
                    .orElseThrow(() -> new RuntimeException("Item not found"));

            if (item.getQuantity() < line.getQuantity()) {
                throw new RuntimeException("Not enough stock for item: " + item.getName());
            }

            // Reduce stock
            item.setQuantity(item.getQuantity() - line.getQuantity());
            itemRepository.save(item);

            // Link line to header
            line.setOrderHeader(header);
            header.getLines().add(line);
        }

        // 4. Save the entire order
        return orderRepository.save(header);
    }
    public List<OrderHeader> getAllOrders() {
    return orderRepository.findAll();
}
}