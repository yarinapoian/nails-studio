package com.example.nails_studio.modules.auth.domain.repository;

import com.example.nails_studio.modules.auth.domain.model.User;
import java.util.Optional;

public interface UserRepository {
    User save(User user);
    Optional<User> findById(Long id);
    Optional<User> findByUsername(String username);
}

