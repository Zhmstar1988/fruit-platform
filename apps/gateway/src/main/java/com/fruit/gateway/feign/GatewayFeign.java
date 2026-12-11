package com.fruit.gateway.feign;

import com.fruit.common.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "fruit-gateway", path = "/internal/gateway")
public interface GatewayFeign {
    @GetMapping("/ping")
    Result<String> ping();
}
