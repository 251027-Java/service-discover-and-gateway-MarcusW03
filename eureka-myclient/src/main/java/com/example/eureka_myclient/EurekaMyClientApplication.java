
package com.example.eureka_myclient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class EurekaMyClientApplication {

	public static void main(String[] args) {
		SpringApplication.run(EurekaMyClientApplication.class, args);
	}

}

@RestController
class MyController {
	@GetMapping("/hello")
	public String hello() {
		return "Hello from Eureka MY-CLIENT";
	}
}
