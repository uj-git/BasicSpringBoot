package com.example.demo.services;

public class HelloService {

    public String buildHelloWorld() {
        return ("Hello World");
    }

    public String buildHelloWithName(String name) {
        return ("Hello, " + name);
    }
}
