package com.fruit.promotion.controller;

import com.fruit.common.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * fruit-promotion C 端 API
 */
@Slf4j
@RestController
@RequestMapping("/api/promotion")
public class PromotionController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("fruit-promotion pong"); }
    @GetMapping("/health")
    public Result<String> health() { return Result.ok("UP"); }
}
