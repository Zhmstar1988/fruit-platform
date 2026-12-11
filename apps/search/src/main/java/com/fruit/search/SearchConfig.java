package com.fruit.search;

import org.springframework.context.annotation.Configuration;
import org.mybatis.spring.annotation.MapperScan;

@Configuration
@MapperScan("com.fruit.search.dao")
public class SearchConfig {
}
