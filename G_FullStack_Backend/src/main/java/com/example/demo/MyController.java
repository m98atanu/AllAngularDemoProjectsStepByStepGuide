package com.example.demo;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.UserRequest;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class MyController {
	
    @GetMapping("/greet")
    public String greet(@RequestParam(name = "name", required=false, defaultValue = "atanu" ) String name) {
        return "Hello, " + name + " from Spring Boot!";
    }

    @PostMapping("/greet")
    public String greetUser(@RequestBody UserRequest request) {
        return "Hello, " + request.getName() + "! Your age is " + request.getAge();
    }
}
