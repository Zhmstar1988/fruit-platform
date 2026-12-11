package com.fruit.inventory.feign;

import com.fruit.common.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "fruit-inventory", path = "/internal/inventory")
public interface InventoryFeign {
    @GetMapping("/ping")
    Result<String> ping();
}
