package com.search.service.inventory.dto;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

@DisplayName("LoginRequest DTO Tests")
public class LoginRequestTest {

    private LoginRequest request;

    @BeforeEach
    void setUp() {
        request = new LoginRequest();
    }

    @Test
    @DisplayName("Should create login request with all fields using constructor")
    void testLoginRequestCreationWithConstructor() {
        request = new LoginRequest("admin", "password123");

        assertEquals("admin", request.getUsername());
        assertEquals("password123", request.getPassword());
    }

    @Test
    @DisplayName("Should set and get username")
    void testSetGetUsername() {
        request.setUsername("john_doe");
        assertEquals("john_doe", request.getUsername());
    }

    @Test
    @DisplayName("Should set and get password")
    void testSetGetPassword() {
        request.setPassword("securepass");
        assertEquals("securepass", request.getPassword());
    }

    @Test
    @DisplayName("Should support null username")
    void testNullUsername() {
        request.setUsername(null);
        assertNull(request.getUsername());
    }

    @Test
    @DisplayName("Should support null password")
    void testNullPassword() {
        request.setPassword(null);
        assertNull(request.getPassword());
    }

    @Test
    @DisplayName("Should support empty strings")
    void testEmptyStrings() {
        request.setUsername("");
        request.setPassword("");

        assertEquals("", request.getUsername());
        assertEquals("", request.getPassword());
    }
}
