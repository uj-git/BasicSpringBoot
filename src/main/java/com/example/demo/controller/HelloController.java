package com.example.demo.controller;

import com.example.demo.entity.UserEntity;
import com.example.demo.repository.UserRepository;
import com.example.demo.services.GreetingService;
import com.example.demo.services.HelloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HelloController {

    @Autowired
    GreetingService greetingService;

    @Autowired
    HelloService helloService;

    @Autowired
    UserRepository userRepository;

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

    @PostMapping("/users")
    public UserEntity saveUser(@RequestBody UserEntity userEntity) {
        return userRepository.save(userEntity);
    }

    @GetMapping("/users")
    public List<UserEntity> getUsers() {
        return userRepository.findAll();
    }
}
