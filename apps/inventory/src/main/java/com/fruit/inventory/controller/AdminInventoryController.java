package com.fruit.inventory.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/inventory")
public class AdminInventoryController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("admin fruit-inventory"); }
}
