package com.fruit.payment.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/payment")
public class AdminPaymentController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("admin fruit-payment"); }
}
