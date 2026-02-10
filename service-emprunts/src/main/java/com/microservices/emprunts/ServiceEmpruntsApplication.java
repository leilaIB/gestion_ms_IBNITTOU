package com.microservices.emprunts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;

@SpringBootApplication
@EnableEurekaClient
@EnableFeignClients
public class ServiceEmpruntsApplication {
    public static void main(String[] args) {
        SpringApplication.run(ServiceEmpruntsApplication.class, args);
    }
}
