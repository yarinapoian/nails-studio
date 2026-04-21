package com.example.nails_studio.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void testUserCreation() {
        User user = new User(1L, "testuser", "password123");

        assertNotNull(user);
        assertEquals(1L, user.getId());
        assertEquals("testuser", user.getUsername());
        assertEquals("password123", user.getPassword());
    }

    @Test
    void testUserSetters() {
        User user = new User(null, "anotheruser", "securepass");

        user.setId(2L);
        user.setUsername("updateduser");
        user.setPassword("newpassword");

        assertEquals(2L, user.getId());
        assertEquals("updateduser", user.getUsername());
        assertEquals("newpassword", user.getPassword());
    }
}
