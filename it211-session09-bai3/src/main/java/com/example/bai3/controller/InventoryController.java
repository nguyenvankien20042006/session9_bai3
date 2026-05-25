package com.example.bai3.controller;

import com.example.bai3.service.InventoryService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InventoryController {
    private InventoryService inventoryService;

    @GetMapping
    public String updateStock() {
        inventoryService.updateStock("pro1", 123);
        return "Update stock";
    }
}
