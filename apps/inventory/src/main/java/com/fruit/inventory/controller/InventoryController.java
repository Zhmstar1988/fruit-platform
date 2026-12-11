package com.fruit.inventory.controller;

import com.fruit.common.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * fruit-inventory C 端 API
 */
@Slf4j
@RestController
@RequestMapping("/api/inventory")
public class InventoryController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("fruit-inventory pong"); }
    @GetMapping("/health")
    public Result<String> health() { return Result.ok("UP"); }
}
