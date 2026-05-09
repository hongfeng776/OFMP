package com.ofmp.inventory.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ofmp.common.exception.BusinessException;
import com.ofmp.common.result.ResultCode;
import com.ofmp.inventory.entity.Inventory;
import com.ofmp.inventory.mapper.InventoryMapper;
import com.ofmp.inventory.service.InventoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InventoryServiceImpl extends ServiceImpl<InventoryMapper, Inventory> implements InventoryService {

    @Override
    public Inventory getByProductId(Long productId) {
        LambdaQueryWrapper<Inventory> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Inventory::getProductId, productId);
        Inventory inventory = this.getOne(queryWrapper);
        if (inventory == null) {
            throw new BusinessException(ResultCode.INVENTORY_NOT_FOUND);
        }
        return inventory;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deductInventory(Long productId, Integer quantity) {
        Inventory inventory = getByProductId(productId);
        
        if (inventory.getQuantity() < quantity) {
            throw new BusinessException(ResultCode.INVENTORY_INSUFFICIENT);
        }
        
        int rows = baseMapper.deductInventory(productId, quantity);
        return rows > 0;
    }
}
