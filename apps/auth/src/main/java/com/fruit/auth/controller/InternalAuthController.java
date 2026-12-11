package com.fruit.auth.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/auth")
public class InternalAuthController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("internal fruit-auth"); }
}
