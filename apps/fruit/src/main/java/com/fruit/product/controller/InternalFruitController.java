package com.fruit.product.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/fruit")
public class InternalFruitController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("internal fruit-fruit"); }
}
