package com.example.ss7b2.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/api/users")
    public String users(Authentication authentication) {

        System.out.println(authentication);

        return "OK";
    }
}