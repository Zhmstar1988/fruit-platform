package com.fruit.auth.feign;

import com.fruit.common.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "fruit-auth", path = "/internal/auth")
public interface AuthFeign {
    @GetMapping("/ping")
    Result<String> ping();
}
