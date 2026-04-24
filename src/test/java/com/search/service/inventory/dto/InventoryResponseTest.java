package com.search.service.inventory.dto;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

@DisplayName("InventoryResponse DTO Tests")
public class InventoryResponseTest {

    private InventoryResponse response;

    @BeforeEach
    void setUp() {
        response = new InventoryResponse(1L, "Tablet", 20, 399.99);
    }

    @Test
    @DisplayName("Should create inventory response with all fields using constructor")
    void testInventoryResponseCreationWithConstructor() {
        response = new InventoryResponse(1L, "Tablet", 20, 399.99);

        assertEquals(1L, response.getId());
        assertEquals("Tablet", response.getProductName());
        assertEquals(20, response.getQuantity());
        assertEquals(399.99, response.getPrice());
    }

    @Test
    @DisplayName("Should set and get id")
    void testSetGetId() {
        response.setId(5L);
        assertEquals(5L, response.getId());
    }

    @Test
    @DisplayName("Should set and get product name")
    void testSetGetProductName() {
        response.setProductName("Headphones");
        assertEquals("Headphones", response.getProductName());
    }

    @Test
    @DisplayName("Should set and get quantity")
    void testSetGetQuantity() {
        response.setQuantity(30);
        assertEquals(30, response.getQuantity());
    }

    @Test
    @DisplayName("Should set and get price")
    void testSetGetPrice() {
        response.setPrice(199.99);
        assertEquals(199.99, response.getPrice());
    }

    @Test
    @DisplayName("Should support null product name")
    void testNullProductName() {
        response.setProductName(null);
        assertNull(response.getProductName());
    }

    @Test
    @DisplayName("Should support null id")
    void testNullId() {
        response.setId(null);
        assertNull(response.getId());
    }
}
