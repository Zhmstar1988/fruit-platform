package com.fruit.auth;

import org.springframework.context.annotation.Configuration;
import org.mybatis.spring.annotation.MapperScan;

@Configuration
@MapperScan("com.fruit.auth.dao")
public class AuthConfig {
}
