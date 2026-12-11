package com.fruit.inventory;

import org.springframework.context.annotation.Configuration;
import org.mybatis.spring.annotation.MapperScan;

@Configuration
@MapperScan("com.fruit.inventory.dao")
public class InventoryConfig {
}
