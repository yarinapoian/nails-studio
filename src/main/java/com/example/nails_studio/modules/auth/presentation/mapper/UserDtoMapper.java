package com.example.nails_studio.modules.auth.presentation.mapper;

import com.example.nails_studio.modules.auth.domain.model.User;
import com.example.nails_studio.modules.auth.contracts.UserDto;
import org.springframework.stereotype.Component;

@Component
public class UserDtoMapper {
    public UserDto toDto(User user) {
        return new UserDto(user.getId(), user.getUsername());
    }
}

