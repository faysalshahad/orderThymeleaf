package com.orderManagement.orderItemCustomer.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.orderManagement.orderItemCustomer.entities.Customer;
import com.orderManagement.orderItemCustomer.services.CustomerService;

@Controller
@RequestMapping("/customers") // This makes the URL start with /customers
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping("/new") // This adds /new to the URL
    public String showForm(Model model) {
        // We pass an empty Customer object so the form has a 'target'
        model.addAttribute("customer", new Customer());
        return "customer-form"; // This MUST match the HTML file name exactly
    }

    @PostMapping("/save")
    public String saveCustomer(@ModelAttribute Customer customer) {
        customerService.save(customer);
        return "redirect:/customers";
    }
    
    @GetMapping
    public String list(Model model) {
        model.addAttribute("customers", customerService.getAll());
        return "customer-list";
    }
}