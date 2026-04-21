package com.example.nails_studio.domain.repository;

import com.example.nails_studio.domain.model.User;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findByUsername(String username);
    User save(User user);
}
