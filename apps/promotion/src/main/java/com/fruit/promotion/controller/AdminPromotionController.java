package com.fruit.promotion.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/promotion")
public class AdminPromotionController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("admin fruit-promotion"); }
}
