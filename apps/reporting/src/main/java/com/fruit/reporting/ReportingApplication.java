package com.fruit.reporting;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
@EnableFeignClients(basePackages = "com.fruit")

@SpringBootApplication(scanBasePackages = {"com.fruit"})
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.fruit")
public class ReportingApplication {
    public static void main(String[] args) {
        SpringApplication.run(ReportingApplication.class, args);
    }
}
