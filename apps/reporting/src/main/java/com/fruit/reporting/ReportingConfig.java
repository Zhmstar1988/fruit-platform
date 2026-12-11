package com.fruit.reporting;

import org.springframework.context.annotation.Configuration;
import org.mybatis.spring.annotation.MapperScan;

@Configuration
@MapperScan("com.fruit.reporting.dao")
public class ReportingConfig {
}
