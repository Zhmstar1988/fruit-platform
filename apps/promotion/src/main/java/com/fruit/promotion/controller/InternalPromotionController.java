package com.fruit.promotion.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/promotion")
public class InternalPromotionController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("internal fruit-promotion"); }
}
