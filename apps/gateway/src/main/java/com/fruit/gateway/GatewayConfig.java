package com.fruit.gateway;

import org.springframework.context.annotation.Configuration;
import org.mybatis.spring.annotation.MapperScan;

@Configuration
@MapperScan("com.fruit.gateway.dao")
public class GatewayConfig {
}
