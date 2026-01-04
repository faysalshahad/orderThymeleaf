package com.orderManagement.orderItemCustomer.controllers;

import java.util.List;

import com.orderManagement.orderItemCustomer.entities.Item;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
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
        List<Item> allItems = itemRepo.findAll();
        OrderHeader order = new OrderHeader();

        // Create one OrderLine for every item in the inventory
        for (Item item : allItems) {
            OrderLine line = new OrderLine();
            line.setItem(item); // Pre-assign the item
            line.setQuantity(0); // Default quantity is 0
            order.getLines().add(line);
        }

        model.addAttribute("order", order);
        model.addAttribute("customers", customerRepo.findAll());
        return "order-form";
    }

    @PostMapping("/save")
    public String saveOrder(@ModelAttribute("order") OrderHeader order) {
        // If updating, delete old order to reset stock levels first
        if (order.getId() != null) {
            orderService.deleteOrder(order.getId());
        }

        // Filter out lines where the user didn't select an item
        List<OrderLine> validLines = order.getLines().stream()
                .filter(l -> l.getItem() != null && l.getItem().getId() != null)
                .toList();

        order.setLines(validLines);
        orderService.saveOrder(order);
        return "redirect:/orders/summary";
    }

    @GetMapping("/summary")
public String viewOrderSummary(Model model) {
    List<OrderHeader> orders = orderService.getAllOrders();
    model.addAttribute("orders", orders);
    return "order-summary";
}
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        OrderHeader order = orderService.getById(id);
        model.addAttribute("order", order);
        model.addAttribute("customers", customerRepo.findAll());
        model.addAttribute("items", itemRepo.findAll());


        if (!order.getLines().isEmpty()) {
            model.addAttribute("selectedItemId", order.getLines().get(0).getItem().getId());
            model.addAttribute("selectedQuantity", order.getLines().get(0).getQuantity());
        }

        return "order-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
        return "redirect:/orders/summary";
    }

    class OrderRequest {
        public Long customerId;
        public List<LineItemDTO> items;
    }

    class LineItemDTO {
        public Long itemId;
        public Integer quantity;
    }
}