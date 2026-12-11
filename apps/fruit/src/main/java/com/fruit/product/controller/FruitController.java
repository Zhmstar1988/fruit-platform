package com.fruit.product.controller;

import com.fruit.common.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * fruit-fruit C 端 API
 */
@Slf4j
@RestController
@RequestMapping("/api/fruit")
public class FruitController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("fruit-fruit pong"); }
    @GetMapping("/health")
    public Result<String> health() { return Result.ok("UP"); }
}
