package com.example.demo;  // This is the package name

import org.springframework.boot.SpringApplication;  // Import SpringApplication
import org.springframework.boot.autoconfigure.SpringBootApplication;  // Import SpringBootApplication

// @SpringBootApplication is a convenience annotation that includes:
// 1. @Configuration - Marks this class as a source of bean definitions for the application context.
// 2. @EnableAutoConfiguration - Tells Spring Boot to configure your application automatically based on the dependencies you have in your classpath.
// 3. @ComponentScan - Tells Spring to scan the current package and its sub-packages for Spring components (like controllers, services, etc.)
@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        // This line runs the application
        SpringApplication.run(DemoApplication.class, args);
    }
}

