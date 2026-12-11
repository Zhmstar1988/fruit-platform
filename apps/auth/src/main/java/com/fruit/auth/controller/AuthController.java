package com.fruit.auth.controller;

import com.fruit.common.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * fruit-auth C 端 API
 */
@Slf4j
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("fruit-auth pong"); }
    @GetMapping("/health")
    public Result<String> health() { return Result.ok("UP"); }
}
