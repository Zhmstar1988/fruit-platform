package com.fruit.search.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/search")
public class InternalSearchController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("internal fruit-search"); }
}
