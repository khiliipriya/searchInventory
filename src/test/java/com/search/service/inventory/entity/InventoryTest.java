package com.search.service.inventory.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

@DisplayName("Inventory Entity Tests")
public class InventoryTest {

    private Inventory inventory;

    @BeforeEach
    void setUp() {
        inventory = new Inventory();
    }

    @Test
    @DisplayName("Should create inventory with all fields")
    void testInventoryCreation() {
        inventory.setId(1L);
        inventory.setProductName("Laptop");
        inventory.setQuantity(10);
        inventory.setPrice(999.99);

        assertEquals(1L, inventory.getId());
        assertEquals("Laptop", inventory.getProductName());
        assertEquals(10, inventory.getQuantity());
        assertEquals(999.99, inventory.getPrice());
    }

    @Test
    @DisplayName("Should set and get product name")
    void testSetGetProductName() {
        inventory.setProductName("Mouse");
        assertEquals("Mouse", inventory.getProductName());
    }

    @Test
    @DisplayName("Should set and get quantity")
    void testSetGetQuantity() {
        inventory.setQuantity(50);
        assertEquals(50, inventory.getQuantity());
    }

    @Test
    @DisplayName("Should set and get price")
    void testSetGetPrice() {
        inventory.setPrice(49.99);
        assertEquals(49.99, inventory.getPrice());
    }

    @Test
    @DisplayName("Should set and get id")
    void testSetGetId() {
        inventory.setId(10L);
        assertEquals(10L, inventory.getId());
    }

    @Test
    @DisplayName("Should handle zero quantity")
    void testZeroQuantity() {
        inventory.setQuantity(0);
        assertEquals(0, inventory.getQuantity());
    }

    @Test
    @DisplayName("Should handle zero price")
    void testZeroPrice() {
        inventory.setPrice(0.0);
        assertEquals(0.0, inventory.getPrice());
    }

    @Test
    @DisplayName("Should support null product name")
    void testNullProductName() {
        inventory.setProductName(null);
        assertNull(inventory.getProductName());
    }
}
