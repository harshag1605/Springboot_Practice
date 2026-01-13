package com.example.day1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class Hello{
    @GetMapping
    public String hello(){
        return "This is first line";
    }
}