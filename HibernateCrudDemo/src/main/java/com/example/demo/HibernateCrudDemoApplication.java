package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Enables Spring Boot component scanning, auto-configuration, and application startup.
@SpringBootApplication
public class HibernateCrudDemoApplication {

	// Starts the embedded server and initializes the Spring application context.
	public static void main(String[] args) {
		SpringApplication.run(HibernateCrudDemoApplication.class, args);
	}

}
