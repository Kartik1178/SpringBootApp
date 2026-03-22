package com.bridgelabz.hellomessagingapp.controller;

/*
 * HelloController.java
 *
 * REST Controller for the Hello Messaging Application.
 * Handles all incoming HTTP requests under the base path /hello
 * and demonstrates GET, POST and PUT HTTP methods across 5 use cases:
 *
 *   UC1 - GET  /hello                          : returns plain greeting
 *   UC2 - GET  /hello/query?name=Mark          : greeting via query parameter
 *   UC3 - GET  /hello/param/{name}             : greeting via path variable
 *   UC4 - POST /hello/post  (JSON body)        : greeting via request body DTO
 *   UC5 - PUT  /hello/put/{firstName}?lastName : greeting via path + query param
 *
 * Author  : Kartikeya
 * Version : 1.0
 * Since   : 2026-03-22
 */

import com.bridgelabz.hellomessagingapp.dto.UserDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
public class HelloController {

    // UC1: Handles GET /hello - returns a basic greeting from BridgeLabz
    @GetMapping
    public String sayHello() {
        return "Hello from BridgeLabz";
    }

    // UC2: Handles GET /hello/query?name=Mark - returns greeting using a query parameter
    @GetMapping("/query")
    public String sayHelloWithQueryParam(@RequestParam String name) {
        return "Hello " + name + " from BridgeLabz";
    }

    // UC3: Handles GET /hello/param/{name} - returns greeting using a path variable
    @GetMapping("/param/{name}")
    public String sayHelloWithPathVariable(@PathVariable String name) {
        return "Hello " + name + " from BridgeLabz";
    }

    // UC4: Handles POST /hello/post - returns greeting using firstName and lastName from JSON request body
    @PostMapping("/post")
    public String sayHelloWithPost(@RequestBody UserDTO userDTO) {
        return "Hello " + userDTO.getFirstName() + " " + userDTO.getLastName() + " from BridgeLabz";
    }

    // UC5: Handles PUT /hello/put/{firstName}?lastName=Taylor - firstName via path variable, lastName via query param
    @PutMapping("/put/{firstName}")
    public String sayHelloWithPut(@PathVariable String firstName, @RequestParam String lastName) {
        return "Hello " + firstName + " " + lastName + " from BridgeLabz";
    }
}
