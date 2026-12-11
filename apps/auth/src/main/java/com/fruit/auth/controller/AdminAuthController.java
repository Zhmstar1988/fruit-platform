package com.fruit.auth.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/auth")
public class AdminAuthController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("admin fruit-auth"); }
}
