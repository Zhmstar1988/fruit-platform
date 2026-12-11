package com.fruit.user;

import org.springframework.context.annotation.Configuration;
import org.mybatis.spring.annotation.MapperScan;

@Configuration
@MapperScan("com.fruit.user.dao")
public class UserConfig {
}
