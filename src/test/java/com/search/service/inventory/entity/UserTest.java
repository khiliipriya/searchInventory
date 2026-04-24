package com.search.service.inventory.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

@DisplayName("User Entity Tests")
public class UserTest {

    private User user;

    @BeforeEach
    void setUp() {
        user = new User();
    }

    @Test
    @DisplayName("Should create user with all fields")
    void testUserCreation() {
        user.setId(1L);
        user.setUsername("testuser");
        user.setPassword("password123");
        user.setRole("USER");

        assertEquals(1L, user.getId());
        assertEquals("testuser", user.getUsername());
        assertEquals("password123", user.getPassword());
        assertEquals("USER", user.getRole());
    }

    @Test
    @DisplayName("Should set and get username")
    void testSetGetUsername() {
        user.setUsername("john_doe");
        assertEquals("john_doe", user.getUsername());
    }

    @Test
    @DisplayName("Should set and get password")
    void testSetGetPassword() {
        user.setPassword("securepass");
        assertEquals("securepass", user.getPassword());
    }

    @Test
    @DisplayName("Should set and get role")
    void testSetGetRole() {
        user.setRole("ADMIN");
        assertEquals("ADMIN", user.getRole());
    }

    @Test
    @DisplayName("Should set and get id")
    void testSetGetId() {
        user.setId(5L);
        assertEquals(5L, user.getId());
    }

    @Test
    @DisplayName("Should support null values")
    void testNullValues() {
        user.setUsername(null);
        user.setPassword(null);
        user.setRole(null);

        assertNull(user.getUsername());
        assertNull(user.getPassword());
        assertNull(user.getRole());
    }
}
