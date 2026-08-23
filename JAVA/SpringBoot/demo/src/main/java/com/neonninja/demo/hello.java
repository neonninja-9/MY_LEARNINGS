package com.neonninja.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class hello{
    @GetMapping("/")
    public String getHello(){
        return "hello";
    }
}