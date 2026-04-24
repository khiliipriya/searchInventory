package com.search.service.inventory.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.jpa.domain.Specification;

import com.search.service.inventory.dto.InventoryRequest;
import com.search.service.inventory.dto.InventoryResponse;
import com.search.service.inventory.entity.Inventory;
import com.search.service.inventory.repository.InventoryRepository;

@ExtendWith(MockitoExtension.class)
@DisplayName("InventoryService Tests")
public class InventoryServiceTest {

    @Mock
    private InventoryRepository inventoryRepository;

    @InjectMocks
    private InventoryService inventoryService;

    private InventoryRequest request;
    private Inventory inventory;

    @BeforeEach
    void setUp() {
        request = new InventoryRequest();
        request.setProductName("Laptop");
        request.setQuantity(10);
        request.setPrice(999.99);

        inventory = new Inventory();
        inventory.setId(1L);
        inventory.setProductName("Laptop");
        inventory.setQuantity(10);
        inventory.setPrice(999.99);
    }

    @Test
    @DisplayName("Should create inventory successfully")
    void testCreateInventory() {
        when(inventoryRepository.save(any(Inventory.class))).thenReturn(inventory);

        InventoryResponse response = inventoryService.create(request);

        assertNotNull(response);
        assertEquals("Laptop", response.getProductName());
        assertEquals(10, response.getQuantity());
        assertEquals(999.99, response.getPrice());
        verify(inventoryRepository, times(1)).save(any(Inventory.class));
    }

    @Test
    @DisplayName("Should get all inventory items")
    void testGetAllInventory() {
        Inventory inventory2 = new Inventory();
        inventory2.setId(2L);
        inventory2.setProductName("Mouse");
        inventory2.setQuantity(50);
        inventory2.setPrice(29.99);

        when(inventoryRepository.findAll()).thenReturn(Arrays.asList(inventory, inventory2));

        List<InventoryResponse> responses = inventoryService.getAll();

        assertEquals(2, responses.size());
        assertEquals("Laptop", responses.get(0).getProductName());
        assertEquals("Mouse", responses.get(1).getProductName());
        verify(inventoryRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should get inventory by id")
    void testGetInventoryById() {
        when(inventoryRepository.findById(1L)).thenReturn(Optional.of(inventory));

        InventoryResponse response = inventoryService.getById(1L);

        assertNotNull(response);
        assertEquals("Laptop", response.getProductName());
        assertEquals(1L, response.getId());
        verify(inventoryRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Should throw exception when inventory not found")
    void testGetInventoryByIdNotFound() {
        when(inventoryRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> inventoryService.getById(99L));
        verify(inventoryRepository, times(1)).findById(99L);
    }

    @Test
    @DisplayName("Should update inventory successfully")
    void testUpdateInventory() {
        InventoryRequest updateRequest = new InventoryRequest();
        updateRequest.setProductName("Updated Laptop");
        updateRequest.setQuantity(20);
        updateRequest.setPrice(1299.99);

        when(inventoryRepository.findById(1L)).thenReturn(Optional.of(inventory));
        when(inventoryRepository.save(any(Inventory.class))).thenReturn(inventory);

        InventoryResponse response = inventoryService.update(1L, updateRequest);

        assertNotNull(response);
        verify(inventoryRepository, times(1)).findById(1L);
        verify(inventoryRepository, times(1)).save(any(Inventory.class));
    }

    @Test
    @DisplayName("Should delete inventory successfully")
    void testDeleteInventory() {
        inventoryService.delete(1L);

        verify(inventoryRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Should search inventory by name")
    void testSearchByName() {
        when(inventoryRepository.findAll(any(Specification.class))).thenReturn(Arrays.asList(inventory));

        List<InventoryResponse> responses = inventoryService.search("Laptop", null, null);

        assertNotNull(responses);
        assertEquals(1, responses.size());
        verify(inventoryRepository, times(1)).findAll(any(Specification.class));
    }

    @Test
    @DisplayName("Should search inventory by minimum quantity")
    void testSearchByMinQty() {
        when(inventoryRepository.findAll(any(Specification.class))).thenReturn(Arrays.asList(inventory));

        List<InventoryResponse> responses = inventoryService.search(null, 5, null);

        assertNotNull(responses);
        verify(inventoryRepository, times(1)).findAll(any(Specification.class));
    }

    @Test
    @DisplayName("Should search inventory by maximum price")
    void testSearchByMaxPrice() {
        when(inventoryRepository.findAll(any(Specification.class))).thenReturn(Arrays.asList(inventory));

        List<InventoryResponse> responses = inventoryService.search(null, null, 1000.0);

        assertNotNull(responses);
        verify(inventoryRepository, times(1)).findAll(any(Specification.class));
    }

    @Test
    @DisplayName("Should return empty list when no items found")
    void testGetAllEmptyList() {
        when(inventoryRepository.findAll()).thenReturn(Arrays.asList());

        List<InventoryResponse> responses = inventoryService.getAll();

        assertTrue(responses.isEmpty());
        verify(inventoryRepository, times(1)).findAll();
    }
}
