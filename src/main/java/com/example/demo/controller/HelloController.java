package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String sayHello() {
        return ("Hello World from Umang");
    }

    @GetMapping("/hello/{name}")
    public String sayHelloToName(@PathVariable String name) {
        return "Hello " + name;
    }

    @GetMapping("/greet")
    public String greet(@RequestParam String name, @RequestParam(defaultValue = "Hello") String greeting) {
        return greeting + ", " + name;
    }
}
