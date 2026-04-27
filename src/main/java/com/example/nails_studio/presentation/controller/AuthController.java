package com.example.nails_studio.presentation.controller;

import com.example.nails_studio.application.command.auth.RegisterUserCommand;
import com.example.nails_studio.application.command.auth.handler.RegisterUserCommandHandler;
import com.example.nails_studio.application.query.auth.LoginUserQuery;
import com.example.nails_studio.application.query.auth.handler.LoginUserQueryHandler;
import com.example.nails_studio.domain.exception.DomainException;
import com.example.nails_studio.presentation.dto.AuthResponseDto;
import com.example.nails_studio.presentation.dto.UserLoginDto;
import com.example.nails_studio.presentation.dto.UserRegistrationDto;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class AuthController {

    private final RegisterUserCommandHandler registerUserCommandHandler;
    private final LoginUserQueryHandler loginUserQueryHandler;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody UserRegistrationDto registrationDto) {
        try {
            RegisterUserCommand command = new RegisterUserCommand(
                    registrationDto.getUsername(),
                    registrationDto.getPassword()
            );
            registerUserCommandHandler.handle(command);
            return new ResponseEntity<>("User registered successfully", HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody UserLoginDto loginDto) {
        try {
            LoginUserQuery query = new LoginUserQuery(loginDto.getUsername(), loginDto.getPassword());
            String token = loginUserQueryHandler.handle(query);
            return new ResponseEntity<>(new AuthResponseDto(token), HttpStatus.OK);
        } catch (DomainException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.UNAUTHORIZED);
        }
    }
}
