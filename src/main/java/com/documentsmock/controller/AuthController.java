package com.documentsmock.controller;

import com.documentsmock.dto.TokenResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @PostMapping("/token")
    public TokenResponse generateToken() {
        return new TokenResponse(
                UUID.randomUUID().toString(),
                3600L
        );
    }
}
