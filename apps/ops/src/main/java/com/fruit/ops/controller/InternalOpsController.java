package com.fruit.ops.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/ops")
public class InternalOpsController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("internal fruit-ops"); }
}
