package com.example.demo.controller;

import com.example.demo.services.GreetingService;
import com.example.demo.services.HelloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @Autowired
    GreetingService greetingService;

    @Autowired
    HelloService helloService;

    @GetMapping("/hello")
    public String sayHello() {
        return helloService.buildHelloWorld();
    }

    @GetMapping("/hello/{name}")
    public String sayHelloToName(@PathVariable String name) {
        return helloService.buildHelloWithName(name);
    }

    @GetMapping("/greet")
    public String greet(@RequestParam String name, @RequestParam(defaultValue = "Hello") String greeting) {
        return greetingService.buildGreeting(name, greeting);
    }
}
