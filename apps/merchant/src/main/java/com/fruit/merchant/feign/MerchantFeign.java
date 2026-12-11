package com.fruit.merchant.feign;

import com.fruit.common.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "fruit-merchant", path = "/internal/merchant")
public interface MerchantFeign {
    @GetMapping("/ping")
    Result<String> ping();
}
