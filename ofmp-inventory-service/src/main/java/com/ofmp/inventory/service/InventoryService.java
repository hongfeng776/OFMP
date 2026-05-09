package com.ofmp.inventory.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ofmp.inventory.entity.Inventory;

public interface InventoryService extends IService<Inventory> {

    Inventory getByProductId(Long productId);

    boolean deductInventory(Long productId, Integer quantity);
}
