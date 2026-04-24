package com.search.service.inventory.dto;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

@DisplayName("LoginResponse DTO Tests")
public class LoginResponseTest {

    private LoginResponse response;

    @BeforeEach
    void setUp() {
        response = new LoginResponse("jwt-token-123");
    }

    @Test
    @DisplayName("Should create login response with token using constructor")
    void testLoginResponseCreationWithConstructor() {
        response = new LoginResponse("jwt-token-123");

        assertEquals("jwt-token-123", response.getToken());
    }

    @Test
    @DisplayName("Should set and get token")
    void testSetGetToken() {
        response.setToken("token-abc-xyz");
        assertEquals("token-abc-xyz", response.getToken());
    }

    @Test
    @DisplayName("Should support null token")
    void testNullToken() {
        response.setToken(null);
        assertNull(response.getToken());
    }

    @Test
    @DisplayName("Should support empty string token")
    void testEmptyToken() {
        response.setToken("");
        assertEquals("", response.getToken());
    }

    @Test
    @DisplayName("Should support long token strings")
    void testLongToken() {
        String longToken = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiaWF0IjoxNTE2MjM5MDIyfQ";
        response.setToken(longToken);
        assertEquals(longToken, response.getToken());
    }
}
