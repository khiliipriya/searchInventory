package com.search.service.inventory.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.search.service.inventory.dto.LoginRequest;
import com.search.service.inventory.entity.User;
import com.search.service.inventory.repository.UserRepository;
import com.search.service.inventory.security.JwtUtil;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
@DisplayName("AuthService Tests")
public class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private JwtUtil jwtUtil;

    @InjectMocks
    private AuthService authService;

    private User testUser;
    private LoginRequest loginRequest;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setId(1L);
        testUser.setUsername("testuser");
        testUser.setPassword("password123");
        testUser.setRole("USER");

        loginRequest = new LoginRequest();
        loginRequest.setUsername("testuser");
        loginRequest.setPassword("password123");
    }

    @Test
    @DisplayName("Should return token for valid credentials")
    void testLoginSuccess() {
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(testUser));
        when(jwtUtil.generateToken("testuser", "USER")).thenReturn("jwt-token-123");

        String token = authService.login(loginRequest);

        assertNotNull(token);
        assertEquals("jwt-token-123", token);
        verify(userRepository, times(1)).findByUsername("testuser");
        verify(jwtUtil, times(1)).generateToken("testuser", "USER");
    }

    @Test
    @DisplayName("Should throw exception when user not found")
    void testLoginUserNotFound() {
        when(userRepository.findByUsername("nonexistent")).thenReturn(Optional.empty());
        loginRequest.setUsername("nonexistent");

        assertThrows(RuntimeException.class, () -> authService.login(loginRequest));
        verify(userRepository, times(1)).findByUsername("nonexistent");
    }

    @Test
    @DisplayName("Should throw exception for invalid password")
    void testLoginInvalidPassword() {
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(testUser));
        loginRequest.setPassword("wrongpassword");

        assertThrows(RuntimeException.class, () -> authService.login(loginRequest));
        verify(userRepository, times(1)).findByUsername("testuser");
        verify(jwtUtil, times(0)).generateToken(anyString(), anyString());
    }

 @Test
@DisplayName("Should handle admin role")
void testLoginWithAdminRole() {
    testUser.setUsername("admin");
    testUser.setRole("ADMIN");

    loginRequest.setUsername("admin");
    loginRequest.setPassword("password123");

    when(userRepository.findByUsername("admin"))
            .thenReturn(Optional.of(testUser));

    when(jwtUtil.generateToken(anyString(), eq("ADMIN")))
            .thenReturn("admin-jwt-token");

    String token = authService.login(loginRequest);

    assertNotNull(token);
    assertEquals("admin-jwt-token", token);

    verify(jwtUtil, times(1))
            .generateToken("admin", "ADMIN");
}

    @Test
    @DisplayName("Should verify user repository is called")
    void testUserRepositoryCalled() {
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(testUser));
        when(jwtUtil.generateToken("testuser", "USER")).thenReturn("token");

        authService.login(loginRequest);

        verify(userRepository, times(1)).findByUsername("testuser");
    }

    @Test
    @DisplayName("Should call JwtUtil with correct username and role")
    void testJwtUtilCalledWithCorrectParams() {
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(testUser));
        when(jwtUtil.generateToken("testuser", "USER")).thenReturn("token");

        authService.login(loginRequest);

        verify(jwtUtil, times(1)).generateToken("testuser", "USER");
    }
}
