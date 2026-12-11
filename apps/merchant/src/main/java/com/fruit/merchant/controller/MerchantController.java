package com.fruit.merchant.controller;

import com.fruit.common.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * fruit-merchant C 端 API
 */
@Slf4j
@RestController
@RequestMapping("/api/merchant")
public class MerchantController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("fruit-merchant pong"); }
    @GetMapping("/health")
    public Result<String> health() { return Result.ok("UP"); }
}
