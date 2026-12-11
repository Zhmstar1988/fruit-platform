package com.fruit.reporting.feign;

import com.fruit.common.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "fruit-reporting", path = "/internal/reporting")
public interface ReportingFeign {
    @GetMapping("/ping")
    Result<String> ping();
}
