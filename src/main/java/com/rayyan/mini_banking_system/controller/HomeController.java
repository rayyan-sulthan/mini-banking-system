package com.rayyan.mini_banking_system.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    String hello(){
        return "mini-banking-system is running";
    }
}
