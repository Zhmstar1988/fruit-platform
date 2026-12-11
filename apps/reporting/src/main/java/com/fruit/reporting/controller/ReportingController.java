package com.fruit.reporting.controller;

import com.fruit.common.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * fruit-reporting C 端 API
 */
@Slf4j
@RestController
@RequestMapping("/api/reporting")
public class ReportingController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("fruit-reporting pong"); }
    @GetMapping("/health")
    public Result<String> health() { return Result.ok("UP"); }
}
