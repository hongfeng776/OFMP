package com.ofmp.payment.controller;

import com.ofmp.common.result.Result;
import com.ofmp.payment.entity.Payment;
import com.ofmp.payment.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/create")
    public Result<Payment> createPayment(
            @RequestParam String orderNo,
            @RequestParam Long userId,
            @RequestParam Integer payType,
            @RequestParam BigDecimal payAmount) {
        Payment payment = paymentService.createPayment(orderNo, userId, payType, payAmount);
        return Result.success(payment);
    }

    @GetMapping("/order/{orderNo}")
    public Result<Payment> getByOrderNo(@PathVariable String orderNo) {
        Payment payment = paymentService.getByOrderNo(orderNo);
        return Result.success(payment);
    }

    @GetMapping("/{payNo}")
    public Result<Payment> getByPayNo(@PathVariable String payNo) {
        Payment payment = paymentService.getByPayNo(payNo);
        return Result.success(payment);
    }
}
