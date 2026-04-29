package com.example.nails_studio.domain.repository;

import com.example.nails_studio.modules.auth.domain.model.User;
import com.example.nails_studio.modules.auth.domain.repository.UserRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

public class FakeUserRepository implements UserRepository {

    private final List<User> users = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(0);

    @Override
    public Optional<User> findById(Long id) {
        return users.stream().filter(user -> user.getId().equals(id)).findFirst();
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return users.stream().filter(user -> user.getUsername().equals(username)).findFirst();
    }

    @Override
    public User save(User user) {
        if (user.getId() == null) {
            user.setId(idCounter.incrementAndGet());
        } else {
            users.removeIf(u -> u.getId().equals(user.getId()));
        }
        users.add(user);
        return user;
    }

    public void clear() {
        users.clear();
        idCounter.set(0);
    }
}
