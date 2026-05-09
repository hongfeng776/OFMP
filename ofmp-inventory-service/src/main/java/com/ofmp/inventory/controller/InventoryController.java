package com.ofmp.inventory.controller;

import com.ofmp.common.result.Result;
import com.ofmp.inventory.entity.Inventory;
import com.ofmp.inventory.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping("/product/{productId}")
    public Result<Inventory> getByProductId(@PathVariable Long productId) {
        Inventory inventory = inventoryService.getByProductId(productId);
        return Result.success(inventory);
    }

    @PostMapping("/deduct")
    public Result<Boolean> deductInventory(
            @RequestParam Long productId,
            @RequestParam Integer quantity) {
        boolean success = inventoryService.deductInventory(productId, quantity);
        return Result.success(success);
    }
}
