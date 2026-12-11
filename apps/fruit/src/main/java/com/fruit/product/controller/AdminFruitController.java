package com.fruit.product.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/fruit")
public class AdminFruitController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("admin fruit-fruit"); }
}
