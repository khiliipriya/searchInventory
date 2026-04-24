package com.search.service.inventory.mapper;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import com.search.service.inventory.dto.InventoryRequest;
import com.search.service.inventory.dto.InventoryResponse;
import com.search.service.inventory.entity.Inventory;

@DisplayName("InventoryMapper Tests")
public class InventoryMapperTest {

    private InventoryRequest request;
    private Inventory inventory;

    @BeforeEach
    void setUp() {
        request = new InventoryRequest();
        inventory = new Inventory();
    }

    @Test
    @DisplayName("Should map InventoryRequest to Inventory entity")
    void testToEntity() {
        request.setProductName("Laptop");
        request.setQuantity(10);
        request.setPrice(999.99);

        Inventory result = InventoryMapper.toEntity(request);

        assertEquals("Laptop", result.getProductName());
        assertEquals(10, result.getQuantity());
        assertEquals(999.99, result.getPrice());
    }

    @Test
    @DisplayName("Should map Inventory entity to InventoryResponse")
    void testToResponse() {
        inventory.setId(1L);
        inventory.setProductName("Mouse");
        inventory.setQuantity(50);
        inventory.setPrice(29.99);

        InventoryResponse result = InventoryMapper.toResponse(inventory);

        assertEquals(1L, result.getId());
        assertEquals("Mouse", result.getProductName());
        assertEquals(50, result.getQuantity());
        assertEquals(29.99, result.getPrice());
    }

    @Test
    @DisplayName("Should handle null product name in request to entity")
    void testToEntityWithNullProductName() {
        request.setProductName(null);
        request.setQuantity(5);
        request.setPrice(100.0);

        Inventory result = InventoryMapper.toEntity(request);

        assertNull(result.getProductName());
        assertEquals(5, result.getQuantity());
        assertEquals(100.0, result.getPrice());
    }

    @Test
    @DisplayName("Should handle null product name in entity to response")
    void testToResponseWithNullProductName() {
        inventory.setId(2L);
        inventory.setProductName(null);
        inventory.setQuantity(20);
        inventory.setPrice(50.0);

        InventoryResponse result = InventoryMapper.toResponse(inventory);

        assertEquals(2L, result.getId());
        assertNull(result.getProductName());
        assertEquals(20, result.getQuantity());
        assertEquals(50.0, result.getPrice());
    }

    @Test
    @DisplayName("Should preserve zero quantity")
    void testToEntityWithZeroQuantity() {
        request.setProductName("Keyboard");
        request.setQuantity(0);
        request.setPrice(79.99);

        Inventory result = InventoryMapper.toEntity(request);

        assertEquals(0, result.getQuantity());
    }

    @Test
    @DisplayName("Should preserve zero price")
    void testToResponseWithZeroPrice() {
        inventory.setId(3L);
        inventory.setProductName("Monitor");
        inventory.setQuantity(10);
        inventory.setPrice(0.0);

        InventoryResponse result = InventoryMapper.toResponse(inventory);

        assertEquals(0.0, result.getPrice());
    }
}
