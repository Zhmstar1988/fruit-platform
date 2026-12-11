package com.fruit.user.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/user")
public class AdminUserController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("admin fruit-user"); }
}
