package com.fruit.search.feign;

import com.fruit.common.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "fruit-search", path = "/internal/search")
public interface SearchFeign {
    @GetMapping("/ping")
    Result<String> ping();
}
