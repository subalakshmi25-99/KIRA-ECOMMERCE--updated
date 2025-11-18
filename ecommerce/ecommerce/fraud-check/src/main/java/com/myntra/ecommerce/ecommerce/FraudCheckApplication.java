package com.myntra.ecommerce.ecommerce;

/**
 * Hello world!
 */

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;

@EnableEurekaClient
@SpringBootApplication

public class FraudCheckApplication {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        SpringApplication.run(FraudCheckApplication.class, args);
    }
}
