package com.ofmp.order.service.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ofmp.common.exception.BusinessException;
import com.ofmp.common.result.Result;
import com.ofmp.common.result.ResultCode;
import com.ofmp.order.dto.CreateOrderDTO;
import com.ofmp.order.entity.Order;
import com.ofmp.order.feign.InventoryFeignClient;
import com.ofmp.order.feign.PaymentFeignClient;
import com.ofmp.order.feign.UserFeignClient;
import com.ofmp.order.mapper.OrderMapper;
import com.ofmp.order.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

@Slf4j
@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {

    @Autowired
    private UserFeignClient userFeignClient;

    @Autowired
    private InventoryFeignClient inventoryFeignClient;

    @Autowired
    private PaymentFeignClient paymentFeignClient;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Order createOrder(CreateOrderDTO createOrderDTO) {
        log.info("开始创建订单，参数：{}", JSON.toJSONString(createOrderDTO));

        Result<Object> userResult = userFeignClient.getById(createOrderDTO.getUserId());
        if (userResult == null || userResult.getCode() != 200 || userResult.getData() == null) {
            throw new BusinessException(ResultCode.USER_NOT_FOUND);
        }
        log.info("用户验证通过");

        Result<Object> inventoryResult = inventoryFeignClient.getByProductId(createOrderDTO.getProductId());
        if (inventoryResult == null || inventoryResult.getCode() != 200 || inventoryResult.getData() == null) {
            throw new BusinessException(ResultCode.INVENTORY_NOT_FOUND);
        }

        Map<String, Object> inventoryMap = JSON.parseObject(JSON.toJSONString(inventoryResult.getData()), Map.class);
        String productName = (String) inventoryMap.get("productName");
        BigDecimal unitPrice = new BigDecimal(inventoryMap.get("unitPrice").toString());
        Integer availableQuantity = (Integer) inventoryMap.get("quantity");

        if (availableQuantity < createOrderDTO.getQuantity()) {
            throw new BusinessException(ResultCode.INVENTORY_INSUFFICIENT);
        }
        log.info("库存验证通过，商品：{}，可用库存：{}", productName, availableQuantity);

        Result<Boolean> deductResult = inventoryFeignClient.deductInventory(
                createOrderDTO.getProductId(),
                createOrderDTO.getQuantity()
        );
        if (deductResult == null || deductResult.getCode() != 200 || !Boolean.TRUE.equals(deductResult.getData())) {
            throw new BusinessException(ResultCode.ORDER_CREATE_FAIL);
        }
        log.info("库存扣减成功");

        Order order = new Order();
        String orderNo = generateOrderNo();
        order.setOrderNo(orderNo);
        order.setUserId(createOrderDTO.getUserId());
        order.setProductId(createOrderDTO.getProductId());
        order.setProductName(productName);
        order.setQuantity(createOrderDTO.getQuantity());
        order.setUnitPrice(unitPrice);
        
        BigDecimal totalAmount = unitPrice.multiply(new BigDecimal(createOrderDTO.getQuantity()));
        order.setTotalAmount(totalAmount);
        order.setPayAmount(BigDecimal.ZERO);
        order.setStatus(0);
        order.setRemark(createOrderDTO.getRemark());

        this.save(order);
        log.info("订单创建成功，订单号：{}", orderNo);

        Result<Object> paymentResult = paymentFeignClient.createPayment(
                orderNo,
                createOrderDTO.getUserId(),
                1,
                totalAmount
        );
        
        if (paymentResult != null && paymentResult.getCode() == 200 && paymentResult.getData() != null) {
            order.setStatus(1);
            order.setPayTime(LocalDateTime.now());
            order.setPayAmount(totalAmount);
            this.updateById(order);
            log.info("支付成功，订单号：{}", orderNo);
        }

        return order;
    }

    @Override
    public Order getByOrderNo(String orderNo) {
        LambdaQueryWrapper<Order> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Order::getOrderNo, orderNo);
        Order order = this.getOne(queryWrapper);
        if (order == null) {
            throw new BusinessException(ResultCode.ORDER_NOT_FOUND);
        }
        return order;
    }

    @Override
    public Order getById(Long id) {
        Order order = super.getById(id);
        if (order == null) {
            throw new BusinessException(ResultCode.ORDER_NOT_FOUND);
        }
        return order;
    }

    private String generateOrderNo() {
        return "ORD" + System.currentTimeMillis();
    }
}
