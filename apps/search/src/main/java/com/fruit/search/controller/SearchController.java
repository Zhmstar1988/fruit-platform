package com.fruit.search.controller;

import com.fruit.common.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * fruit-search C 端 API
 */
@Slf4j
@RestController
@RequestMapping("/api/search")
public class SearchController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("fruit-search pong"); }
    @GetMapping("/health")
    public Result<String> health() { return Result.ok("UP"); }
}
