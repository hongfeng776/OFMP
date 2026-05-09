package com.ofmp.payment.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ofmp.payment.entity.Payment;

import java.math.BigDecimal;

public interface PaymentService extends IService<Payment> {

    Payment createPayment(String orderNo, Long userId, Integer payType, BigDecimal payAmount);

    Payment getByOrderNo(String orderNo);

    Payment getByPayNo(String payNo);
}
