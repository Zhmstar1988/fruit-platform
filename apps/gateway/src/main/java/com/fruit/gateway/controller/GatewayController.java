package com.fruit.gateway.controller;

import com.fruit.common.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * fruit-gateway C 端 API
 */
@Slf4j
@RestController
@RequestMapping("/api/gateway")
public class GatewayController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("fruit-gateway pong"); }
    @GetMapping("/health")
    public Result<String> health() { return Result.ok("UP"); }
}
