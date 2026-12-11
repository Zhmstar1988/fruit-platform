package com.fruit.ops.controller;

import com.fruit.common.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * fruit-ops C 端 API
 */
@Slf4j
@RestController
@RequestMapping("/api/ops")
public class OpsController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("fruit-ops pong"); }
    @GetMapping("/health")
    public Result<String> health() { return Result.ok("UP"); }
}
