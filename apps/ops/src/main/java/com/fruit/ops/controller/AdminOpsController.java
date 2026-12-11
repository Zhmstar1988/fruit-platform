package com.fruit.ops.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/ops")
public class AdminOpsController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("admin fruit-ops"); }
}
