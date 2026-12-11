package com.fruit.merchant.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/merchant")
public class InternalMerchantController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("internal fruit-merchant"); }
}
