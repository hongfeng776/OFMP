package com.ofmp.order.feign;

import com.ofmp.common.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

@FeignClient(name = "payment-service")
public interface PaymentFeignClient {

    @PostMapping("/payment/create")
    Result<Object> createPayment(
            @RequestParam("orderNo") String orderNo,
            @RequestParam("userId") Long userId,
            @RequestParam("payType") Integer payType,
            @RequestParam("payAmount") BigDecimal payAmount);
}
