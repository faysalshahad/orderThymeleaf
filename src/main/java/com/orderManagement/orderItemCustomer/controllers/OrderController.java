package com.orderManagement.orderItemCustomer.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.orderManagement.orderItemCustomer.entities.Item;
import com.orderManagement.orderItemCustomer.entities.OrderHeader;
import com.orderManagement.orderItemCustomer.entities.OrderLine;
import com.orderManagement.orderItemCustomer.repositories.CustomerRepository;
import com.orderManagement.orderItemCustomer.repositories.ItemRepository;
import com.orderManagement.orderItemCustomer.services.OrderService;

@Controller
@RequestMapping("/orders")
public class OrderController {

    @Autowired private OrderService orderService;
    @Autowired private CustomerRepository customerRepo;
    @Autowired private ItemRepository itemRepo;

    @GetMapping("/new")
    public String showOrderForm(Model model) {
        model.addAttribute("customers", customerRepo.findAll());
        model.addAttribute("items", itemRepo.findAll());
        return "order-form";
    }

    @PostMapping("/save")
    public String saveOrder(@RequestParam Long customerId, 
                            @RequestParam Long itemId, 
                            @RequestParam Integer quantity) {
        
        // For simplicity in this beginner example, we are adding 1 item per order
        OrderLine line = new OrderLine();
        Item item = new Item();
        item.setId(itemId);
        line.setItem(item);
        line.setQuantity(quantity);

        orderService.placeOrder(customerId, List.of(line));

        return "redirect:/orders/summary"; // Redirect back to list
    }
    @GetMapping("/summary")
public String viewOrderSummary(Model model) {
    List<OrderHeader> orders = orderService.getAllOrders();
    model.addAttribute("orders", orders);
    return "order-summary";
}
}