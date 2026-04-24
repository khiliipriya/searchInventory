package com.search.service.inventory.dto;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

@DisplayName("InventoryRequest DTO Tests")
public class InventoryRequestTest {

    private InventoryRequest request;

    @BeforeEach
    void setUp() {
        request = new InventoryRequest();
    }

    @Test
    @DisplayName("Should create inventory request with all fields")
    void testInventoryRequestCreation() {
        request.setProductName("Keyboard");
        request.setQuantity(25);
        request.setPrice(79.99);

        assertEquals("Keyboard", request.getProductName());
        assertEquals(25, request.getQuantity());
        assertEquals(79.99, request.getPrice());
    }

    @Test
    @DisplayName("Should set and get product name")
    void testSetGetProductName() {
        request.setProductName("Monitor");
        assertEquals("Monitor", request.getProductName());
    }

    @Test
    @DisplayName("Should set and get quantity")
    void testSetGetQuantity() {
        request.setQuantity(15);
        assertEquals(15, request.getQuantity());
    }

    @Test
    @DisplayName("Should set and get price")
    void testSetGetPrice() {
        request.setPrice(299.99);
        assertEquals(299.99, request.getPrice());
    }

    @Test
    @DisplayName("Should support null product name")
    void testNullProductName() {
        request.setProductName(null);
        assertNull(request.getProductName());
    }

    @Test
    @DisplayName("Should handle negative quantity")
    void testNegativeQuantity() {
        request.setQuantity(-5);
        assertEquals(-5, request.getQuantity());
    }

    @Test
    @DisplayName("Should handle negative price")
    void testNegativePrice() {
        request.setPrice(-10.0);
        assertEquals(-10.0, request.getPrice());
    }
}
