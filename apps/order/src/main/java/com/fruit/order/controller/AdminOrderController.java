package com.fruit.order.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/order")
public class AdminOrderController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("admin fruit-order"); }
}
