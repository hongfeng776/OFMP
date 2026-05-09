package com.ofmp.inventory.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ofmp.inventory.entity.Inventory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface InventoryMapper extends BaseMapper<Inventory> {

    int deductInventory(@Param("productId") Long productId, @Param("quantity") Integer quantity);
}
