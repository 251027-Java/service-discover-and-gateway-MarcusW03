package com.example.eureka_gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class GatewayApp {

    public static void main(String[] args) {
        SpringApplication.run(GatewayApp.class, args);
    }

    // Note: Routes are usually defined in application.yml,
    // but can be defined via @Bean RouteLocatorBuilder if preferred.
}

@RestController
class MyController {
	@GetMapping("/hello")
	public String hello() {
		return "Hello from Eureka Gateway";
	}
}