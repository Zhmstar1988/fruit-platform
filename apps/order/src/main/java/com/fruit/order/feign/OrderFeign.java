package com.fruit.order.feign;

import com.fruit.common.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "fruit-order", path = "/internal/order")
public interface OrderFeign {
    @GetMapping("/ping")
    Result<String> ping();
}
