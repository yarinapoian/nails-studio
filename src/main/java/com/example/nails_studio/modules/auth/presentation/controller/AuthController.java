package com.example.nails_studio.modules.auth.presentation.controller;

import com.example.nails_studio.modules.auth.contracts.AuthService;
import com.example.nails_studio.modules.auth.contracts.UserDto;
import com.example.nails_studio.modules.auth.presentation.dto.LoginRequest;
import com.example.nails_studio.modules.auth.presentation.dto.LoginResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserDto> register(@RequestBody LoginRequest request) {
        try {
            UserDto userDto = authService.register(request.getUsername(), request.getPassword());
            return new ResponseEntity<>(userDto, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(null, HttpStatus.CONFLICT);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        try {
            String token = authService.login(request.getUsername(), request.getPassword());
            return new ResponseEntity<>(new LoginResponse(token), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.UNAUTHORIZED);
        }
    }
}

