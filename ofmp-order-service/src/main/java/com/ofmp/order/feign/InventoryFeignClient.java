package com.ofmp.order.feign;

import com.ofmp.common.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "inventory-service")
public interface InventoryFeignClient {

    @GetMapping("/inventory/product/{productId}")
    Result<Object> getByProductId(@PathVariable("productId") Long productId);

    @PostMapping("/inventory/deduct")
    Result<Boolean> deductInventory(
            @RequestParam("productId") Long productId,
            @RequestParam("quantity") Integer quantity);
}
