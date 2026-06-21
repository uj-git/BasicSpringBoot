package com.example.demo.services;

import org.springframework.stereotype.Service;

@Service
public class HelloService {

    public String buildHelloWorld() {
        return ("Hello World");
    }

    public String buildHelloWithName(String name) {
        return ("Hello, " + name);
    }
}
