package com.fruit.order.controller;

import com.fruit.common.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * fruit-order C 端 API
 */
@Slf4j
@RestController
@RequestMapping("/api/order")
public class OrderController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("fruit-order pong"); }
    @GetMapping("/health")
    public Result<String> health() { return Result.ok("UP"); }
}
