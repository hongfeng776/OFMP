package com.ofmp.order.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ofmp.order.dto.CreateOrderDTO;
import com.ofmp.order.entity.Order;

public interface OrderService extends IService<Order> {

    Order createOrder(CreateOrderDTO createOrderDTO);

    Order getByOrderNo(String orderNo);

    Order getById(Long id);
}
