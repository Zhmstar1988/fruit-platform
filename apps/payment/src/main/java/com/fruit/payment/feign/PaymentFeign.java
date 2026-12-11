package com.fruit.payment.feign;

import com.fruit.common.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "fruit-payment", path = "/internal/payment")
public interface PaymentFeign {
    @GetMapping("/ping")
    Result<String> ping();
}
