package com.fruit.merchant.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/merchant")
public class AdminMerchantController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("admin fruit-merchant"); }
}
