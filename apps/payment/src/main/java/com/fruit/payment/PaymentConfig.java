package com.fruit.payment;

import org.springframework.context.annotation.Configuration;
import org.mybatis.spring.annotation.MapperScan;

@Configuration
@MapperScan("com.fruit.payment.dao")
public class PaymentConfig {
}
