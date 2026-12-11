package com.fruit.promotion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
@EnableFeignClients(basePackages = "com.fruit")

@SpringBootApplication(scanBasePackages = {"com.fruit"})
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.fruit")
public class PromotionApplication {
    public static void main(String[] args) {
        SpringApplication.run(PromotionApplication.class, args);
    }
}
