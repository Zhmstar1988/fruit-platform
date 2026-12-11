package com.fruit.payment.controller;

import com.fruit.common.result.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/payment")
public class InternalPaymentController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("internal fruit-payment"); }
}
