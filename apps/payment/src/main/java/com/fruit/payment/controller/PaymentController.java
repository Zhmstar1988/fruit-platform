package com.fruit.payment.controller;

import com.fruit.common.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * fruit-payment C 端 API
 */
@Slf4j
@RestController
@RequestMapping("/api/payment")
public class PaymentController {
    @GetMapping("/ping")
    public Result<String> ping() { return Result.ok("fruit-payment pong"); }
    @GetMapping("/health")
    public Result<String> health() { return Result.ok("UP"); }
}
