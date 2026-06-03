package com.example.ss7b2.controller;

import com.example.ss7b2.dto.LoginRequest;
import com.example.ss7b2.jwt.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        if ("admin".equals(request.getUsername())
                && "123456".equals(request.getPassword())) {

            return jwtTokenProvider.generateToken(
                    request.getUsername()
            );
        }

        return "Sai tài khoản hoặc mật khẩu";
    }


}