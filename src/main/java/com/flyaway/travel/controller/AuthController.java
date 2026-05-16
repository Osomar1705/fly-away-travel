package com.flyaway.travel.controller;

import com.flyaway.travel.dto.LoginDto;
import com.flyaway.travel.dto.TokenDto;
import com.flyaway.travel.dto.UserRegisterDto;
import com.flyaway.travel.dto.UserResponseDto;
import com.flyaway.travel.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/users/register")
    public ResponseEntity<UserResponseDto> register(@Valid @RequestBody UserRegisterDto request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/auth/login")
    public ResponseEntity<TokenDto> login(@Valid @RequestBody LoginDto request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
