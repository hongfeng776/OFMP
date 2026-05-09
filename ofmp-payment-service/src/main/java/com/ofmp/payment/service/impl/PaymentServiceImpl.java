package com.ofmp.payment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ofmp.common.exception.BusinessException;
import com.ofmp.common.result.ResultCode;
import com.ofmp.payment.entity.Payment;
import com.ofmp.payment.mapper.PaymentMapper;
import com.ofmp.payment.service.PaymentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PaymentServiceImpl extends ServiceImpl<PaymentMapper, Payment> implements PaymentService {

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Payment createPayment(String orderNo, Long userId, Integer payType, BigDecimal payAmount) {
        Payment payment = new Payment();
        payment.setPayNo(generatePayNo());
        payment.setOrderNo(orderNo);
        payment.setUserId(userId);
        payment.setPayType(payType);
        payment.setPayAmount(payAmount);
        payment.setStatus(0);
        
        this.save(payment);
        
        payment.setStatus(1);
        payment.setPayTime(LocalDateTime.now());
        payment.setThirdPayNo(UUID.randomUUID().toString().replace("-", "").substring(0, 20));
        this.updateById(payment);
        
        return payment;
    }

    @Override
    public Payment getByOrderNo(String orderNo) {
        LambdaQueryWrapper<Payment> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Payment::getOrderNo, orderNo);
        return this.getOne(queryWrapper);
    }

    @Override
    public Payment getByPayNo(String payNo) {
        LambdaQueryWrapper<Payment> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Payment::getPayNo, payNo);
        Payment payment = this.getOne(queryWrapper);
        if (payment == null) {
            throw new BusinessException(ResultCode.PAYMENT_NOT_FOUND);
        }
        return payment;
    }

    private String generatePayNo() {
        return "PAY" + System.currentTimeMillis();
    }
}
