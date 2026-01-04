package com.orderManagement.orderItemCustomer.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.orderManagement.orderItemCustomer.entities.Item;
import com.orderManagement.orderItemCustomer.services.ItemService;

@Controller
@RequestMapping("/items")
public class ItemController {
    @Autowired
    private ItemService itemService;

    @GetMapping
    public String listItems(Model model) {
        model.addAttribute("items", itemService.getAll());
        return "item-list";
    }

    @GetMapping("/new")
    public String showForm(Item item) { return "item-form"; }

    @PostMapping("/save")
    public String saveItem(Item item) {
        itemService.save(item);
        return "redirect:/items";
    }
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Item existingItem = itemService.getById(id);
        model.addAttribute("item", existingItem);
        return "item-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteItem(@PathVariable Long id) {
        itemService.delete(id);
        return "redirect:/items";
    }
}