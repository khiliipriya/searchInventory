package com.search.service.inventory;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;

@SpringBootTest
@DisplayName("DemoApplication Integration Tests")
public class DemoApplicationIntegrationTest {

    @Autowired
    private ApplicationContext applicationContext;

    @Test
    @DisplayName("Should load application context")
    void testApplicationContextLoads() {
        assertNotNull(applicationContext);
    }

    @Test
    @DisplayName("Should have AuthService bean")
    void testAuthServiceBeanExists() {
        assertTrue(applicationContext.containsBean("authService"));
    }

    @Test
    @DisplayName("Should have InventoryService bean")
    void testInventoryServiceBeanExists() {
        assertTrue(applicationContext.containsBean("inventoryService"));
    }

    @Test
    @DisplayName("Should have AuthController bean")
    void testAuthControllerBeanExists() {
        assertTrue(applicationContext.containsBean("authController"));
    }

    @Test
    @DisplayName("Should have InventoryController bean")
    void testInventoryControllerBeanExists() {
        assertTrue(applicationContext.containsBean("inventoryController"));
    }

    @Test
    @DisplayName("Should have JwtUtil bean")
    void testJwtUtilBeanExists() {
        assertTrue(applicationContext.containsBean("jwtUtil"));
    }

    @Test
    @DisplayName("Should have UserRepository bean")
    void testUserRepositoryBeanExists() {
        assertTrue(applicationContext.containsBean("userRepository"));
    }

    @Test
    @DisplayName("Should have InventoryRepository bean")
    void testInventoryRepositoryBeanExists() {
        assertTrue(applicationContext.containsBean("inventoryRepository"));
    }

    @Test
    @DisplayName("Application context should not be null")
    void testApplicationContextNotNull() {
        assertNotNull(applicationContext);
    }

    @Test
    @DisplayName("Should have at least 8 beans")
    void testBeanCount() {
        int beanCount = applicationContext.getBeanDefinitionCount();
        assertTrue(beanCount >= 8);
    }
}
