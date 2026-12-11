package com.fruit.order.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/order")
public class InternalOrderController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("internal fruit-order"); }
}
