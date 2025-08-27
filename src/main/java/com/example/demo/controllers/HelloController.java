package com.example.demo.controllers;

import com.example.demo.dtos.Message;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    public static void main(String[] args) {
        System.out.println("HELLO");
    }

    @GetMapping("/hello")
    public Message sayHello(){
        return new Message("hello eiei");
    }

    @PostMapping("/hello")
    public Message postMethodName(@RequestBody Message message){
        return message;
    }

}
