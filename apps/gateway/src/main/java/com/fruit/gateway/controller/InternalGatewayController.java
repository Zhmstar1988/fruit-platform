package com.fruit.gateway.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/gateway")
public class InternalGatewayController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("internal fruit-gateway"); }
}
