package com.fruit.user.feign;

import com.fruit.common.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "fruit-user", path = "/internal/user")
public interface UserFeign {
    @GetMapping("/ping")
    Result<String> ping();
}
