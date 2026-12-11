package com.fruit.merchant;

import org.springframework.context.annotation.Configuration;
import org.mybatis.spring.annotation.MapperScan;

@Configuration
@MapperScan("com.fruit.merchant.dao")
public class MerchantConfig {
}
