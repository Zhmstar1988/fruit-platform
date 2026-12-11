package com.fruit.ops;

import org.springframework.context.annotation.Configuration;
import org.mybatis.spring.annotation.MapperScan;

@Configuration
@MapperScan("com.fruit.ops.dao")
public class OpsConfig {
}
