package com.example.nails_studio.modules.auth.application.service;

import com.example.nails_studio.modules.auth.application.command.RegisterUserCommand;
import com.example.nails_studio.modules.auth.application.command.LoginUserCommand;
import com.example.nails_studio.modules.auth.application.command.handler.RegisterUserCommandHandler;
import com.example.nails_studio.modules.auth.application.command.handler.LoginUserCommandHandler;
import com.example.nails_studio.modules.auth.contracts.AuthService;
import com.example.nails_studio.modules.auth.contracts.UserDto;
import com.example.nails_studio.modules.auth.domain.model.User;
import com.example.nails_studio.modules.auth.presentation.mapper.UserDtoMapper;
import org.springframework.stereotype.Service;

@Service
public class AuthApplicationService implements AuthService {
    private final RegisterUserCommandHandler registerUserCommandHandler;
    private final LoginUserCommandHandler loginUserCommandHandler;
    private final UserDtoMapper userDtoMapper;

    public AuthApplicationService(RegisterUserCommandHandler registerUserCommandHandler,
                                 LoginUserCommandHandler loginUserCommandHandler,
                                 UserDtoMapper userDtoMapper) {
        this.registerUserCommandHandler = registerUserCommandHandler;
        this.loginUserCommandHandler = loginUserCommandHandler;
        this.userDtoMapper = userDtoMapper;
    }

    @Override
    public UserDto register(String username, String password) {
        User user = registerUserCommandHandler.handle(new RegisterUserCommand(username, password));
        return userDtoMapper.toDto(user);
    }

    @Override
    public String login(String username, String password) {
        return loginUserCommandHandler.handle(new LoginUserCommand(username, password));
    }
}

