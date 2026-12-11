package com.fruit.reporting.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/reporting")
public class InternalReportingController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("internal fruit-reporting"); }
}
