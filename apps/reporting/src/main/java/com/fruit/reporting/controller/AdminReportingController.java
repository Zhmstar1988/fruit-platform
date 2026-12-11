package com.fruit.reporting.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/reporting")
public class AdminReportingController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("admin fruit-reporting"); }
}
