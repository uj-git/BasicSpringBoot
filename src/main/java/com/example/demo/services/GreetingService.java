package com.example.demo.services;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    public String buildGreeting(String name, String greeting) {
        return greeting + ", " + name;
    }
}
