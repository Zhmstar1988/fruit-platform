package com.fruit.ops.feign;

import com.fruit.common.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "fruit-ops", path = "/internal/ops")
public interface OpsFeign {
    @GetMapping("/ping")
    Result<String> ping();
}
