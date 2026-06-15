package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/home")
    String sayHello(){
        return "Hello World";
    }
    @GetMapping("/h")
    String sayNOtHello(){
        return "Not a hello world";
    }

}
