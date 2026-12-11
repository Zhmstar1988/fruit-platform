package com.fruit.gateway.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/gateway")
public class AdminGatewayController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("admin fruit-gateway"); }
}
