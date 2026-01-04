package com.orderManagement.orderItemCustomer.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.orderManagement.orderItemCustomer.entities.Item;
import com.orderManagement.orderItemCustomer.repositories.ItemRepository;

@Service
public class ItemService {
    @Autowired private ItemRepository itemRepository;

    public List<Item> getAll() { return itemRepository.findAll(); }
    public void save(Item item) { itemRepository.save(item); }
    public void delete(Long id) { itemRepository.deleteById(id); }
    public Item getById(Long id) {
        return itemRepository.findById(id).orElse(null);
    }
}