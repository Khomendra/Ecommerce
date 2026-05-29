package com.khomendra.ecommerce.gateway;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class ApiGatewayApplication {

    public static void main(String[] args) {
        log.info("Starting Ecommerce API Gateway");
        SpringApplication.run(ApiGatewayApplication.class, args);
    }
}
