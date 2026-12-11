package com.fruit.product.feign;

import com.fruit.common.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "fruit-fruit", path = "/internal/fruit")
public interface FruitFeign {
    @GetMapping("/ping")
    Result<String> ping();
}
