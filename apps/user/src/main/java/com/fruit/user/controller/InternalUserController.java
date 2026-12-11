package com.fruit.user.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/user")
public class InternalUserController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("internal fruit-user"); }
}
