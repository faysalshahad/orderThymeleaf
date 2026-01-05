package com.orderManagement.orderItemCustomer.services;

import java.time.LocalDateTime;
import java.util.List;

import com.orderManagement.orderItemCustomer.repositories.OrderLineRepository;
import org.hibernate.query.Order;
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
    @Autowired
    private OrderLineRepository orderLineRepository;

    @Transactional
    public OrderHeader saveOrder(OrderHeader order) {

        Customer customer = customerRepository.findById(order.getCustomer().getId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        order.setCustomer(customer);
        order.setOrderDate(new java.util.Date());


//        for (OrderLine line : order.getLines()) {
//            Item item = itemRepository.findById(line.getItem().getId())
//                    .orElseThrow(() -> new RuntimeException("Item not found"));
//
//            if (item.getQuantity() < line.getQuantity()) {
//                throw new RuntimeException("Insufficient stock for: " + item.getName());
//            }
//
//            // Deduct Stock
//            item.setQuantity(item.getQuantity() - line.getQuantity());
//            itemRepository.save(item);
//
//            // Price Snapshot. Copy/Keeping/Storing the current price to the line item
//            line.setPriceAtPurchase(item.getPrice());
//
//            // Link bidirectional relationship
//            line.setOrderHeader(order);
//        }
        return orderRepository.save(order);
    }

    public List<OrderHeader> getAllOrders() {
    return orderRepository.findAll();
}
    public OrderHeader getById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }

    @Transactional
    public void deleteOrder(Long id) {
        OrderHeader order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // Restore stock by looping through lines and add quantities back to items
        for (OrderLine line : order.getLines()) {
            Item item = line.getItem();
            item.setQuantity(item.getQuantity() + line.getQuantity());
            itemRepository.save(item);
        }

        orderRepository.delete(order);
    }

    //**********************Order Line Service***************************

    @Transactional
    public OrderLine saveOrderLine(OrderLine orderLine, Long orderHeaderId){
        OrderHeader parentId = new OrderHeader();
        parentId.setId(orderHeaderId);
        orderLine.setOrderHeader(parentId);
        return orderLineRepository.save(orderLine);
    }

    public List<OrderLine> getAllOrderLines(Long orderHeaderId){
       return orderLineRepository.getAllOrderLinesByOrderHeaderId(orderHeaderId);
    }

    public OrderLine findOrderLineById(Long  orderLineId){
        return orderLineRepository.findById(orderLineId).orElseThrow(()-> new RuntimeException("Order Line does not exist in this ID: " + orderLineId));
    }
}