package com.example.nails_studio.presentation.controller;

import com.example.nails_studio.application.service.AuthService;
import com.example.nails_studio.domain.exception.DomainException;
import com.example.nails_studio.domain.model.User;
import com.example.nails_studio.presentation.dto.AuthResponseDto;
import com.example.nails_studio.presentation.dto.UserLoginDto;
import com.example.nails_studio.presentation.dto.UserRegistrationDto;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody UserRegistrationDto registrationDto) {
        try {
            User user = authService.register(registrationDto.getUsername(), registrationDto.getPassword());
            return new ResponseEntity<>("User registered successfully", HttpStatus.CREATED);
        } catch (DomainException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody UserLoginDto loginDto) {
        try {
            String token = authService.login(loginDto.getUsername(), loginDto.getPassword());
            return new ResponseEntity<>(new AuthResponseDto(token), HttpStatus.OK);
        } catch (DomainException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.UNAUTHORIZED);
        }
    }
}
