package com.fruit.user.controller;

import com.fruit.common.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * fruit-user C 端 API
 */
@Slf4j
@RestController
@RequestMapping("/api/user")
public class UserController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("fruit-user pong"); }
    @GetMapping("/health")
    public Result<String> health() { return Result.ok("UP"); }
}
