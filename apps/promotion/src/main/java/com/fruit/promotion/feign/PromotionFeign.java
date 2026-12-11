package com.fruit.promotion.feign;

import com.fruit.common.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "fruit-promotion", path = "/internal/promotion")
public interface PromotionFeign {
    @GetMapping("/ping")
    Result<String> ping();
}
