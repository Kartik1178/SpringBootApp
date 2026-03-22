package com.bridgelabz.hellomessagingapp;

/*
 * HelloMessagingAppApplication.java
 *
 * Main entry point for the Hello REST API Messaging Application.
 * Built using Spring Boot, this app demonstrates various HTTP methods
 * GET, POST, PUT via a REST Controller across 5 use cases.
 *
 * Author  : Kartikeya
 * Version : 1.0
 * Since   : 2026-03-22
 */

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HelloMessagingAppApplication {

    // Launches the embedded Tomcat server and starts the Spring application context
    public static void main(String[] args) {
        SpringApplication.run(HelloMessagingAppApplication.class, args);
    }
}
