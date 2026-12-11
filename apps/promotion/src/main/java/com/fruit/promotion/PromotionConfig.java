package com.fruit.promotion;

import org.springframework.context.annotation.Configuration;
import org.mybatis.spring.annotation.MapperScan;

@Configuration
@MapperScan("com.fruit.promotion.dao")
public class PromotionConfig {
}
