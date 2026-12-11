package com.fruit.search.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/search")
public class AdminSearchController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("admin fruit-search"); }
}
