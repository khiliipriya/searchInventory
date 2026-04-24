package com.search.service.inventory.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.search.service.inventory.dto.InventoryRequest;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
@DisplayName("InventoryController Integration Tests")
public class InventoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private InventoryRequest request;

    @BeforeEach
    void setUp() {
        request = new InventoryRequest();
        request.setProductName("Laptop");
        request.setQuantity(10);
        request.setPrice(999.99);
    }

    // 🔥 Helper method to create inventory and return ID
    private Long createInventoryAndReturnId() throws Exception {
        String response = mockMvc.perform(post("/api/v1/inventories")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        JsonNode jsonNode = objectMapper.readTree(response);
        return jsonNode.get("id").asLong();
    }

    @Test
    void testCreateInventory() throws Exception {
        mockMvc.perform(post("/api/v1/inventories")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    @Test
    void testGetAllInventory() throws Exception {
        createInventoryAndReturnId(); // ensure data exists

        mockMvc.perform(get("/api/v1/inventories"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetInventoryById() throws Exception {
        Long id = createInventoryAndReturnId();

        mockMvc.perform(get("/api/v1/inventories/" + id))
                .andExpect(status().isOk());
    }

    @Test
    void testUpdateInventory() throws Exception {
        Long id = createInventoryAndReturnId();

        request.setProductName("Updated Laptop");

        mockMvc.perform(put("/api/v1/inventories/" + id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    @Test
    void testDeleteInventory() throws Exception {
        Long id = createInventoryAndReturnId();

        mockMvc.perform(delete("/api/v1/inventories/" + id))
                .andExpect(status().isOk());
    }

    @Test
    void testSearchByName() throws Exception {
        createInventoryAndReturnId();

        mockMvc.perform(get("/api/v1/inventories/search?name=Laptop"))
                .andExpect(status().isOk());
    }

    @Test
    void testSearchWithMultipleParams() throws Exception {
        createInventoryAndReturnId();

        mockMvc.perform(get("/api/v1/inventories/search?name=Laptop&minQty=5&maxPrice=1000.0"))
                .andExpect(status().isOk());
    }

    @Test
    void testSearchWithNoParams() throws Exception {
        createInventoryAndReturnId();

        mockMvc.perform(get("/api/v1/inventories/search"))
                .andExpect(status().isOk());
    }
}