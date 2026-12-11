package com.fruit.inventory.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/inventory")
public class InternalInventoryController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("internal fruit-inventory"); }
}
