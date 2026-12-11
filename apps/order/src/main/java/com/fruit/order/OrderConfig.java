package com.fruit.order;

import org.springframework.context.annotation.Configuration;
import org.mybatis.spring.annotation.MapperScan;

@Configuration
@MapperScan("com.fruit.order.dao")
public class OrderConfig {
}
