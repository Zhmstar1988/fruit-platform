package com.fruit.product;

import org.springframework.context.annotation.Configuration;
import org.mybatis.spring.annotation.MapperScan;

@Configuration
@MapperScan("com.fruit.product.dao")
public class FruitConfig {
}
