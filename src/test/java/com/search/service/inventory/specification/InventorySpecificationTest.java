package com.search.service.inventory.specification;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import org.springframework.data.jpa.domain.Specification;
import com.search.service.inventory.entity.Inventory;

@DisplayName("InventorySpecification Tests")
public class InventorySpecificationTest {

    private Specification<Inventory> spec;

    @BeforeEach
    void setUp() {
        spec = null;
    }

    @Test
    @DisplayName("Should create name specification")
    void testNameSpecification() {
        spec = InventorySpecification.name("Laptop");
        assertNotNull(spec);
    }

    @Test
    @DisplayName("Should handle null name parameter")
    void testNameSpecificationWithNull() {
        spec = InventorySpecification.name(null);
        assertNotNull(spec);
    }

    @Test
    @DisplayName("Should handle empty name parameter")
    void testNameSpecificationWithEmpty() {
        spec = InventorySpecification.name("");
        assertNotNull(spec);
    }

    @Test
    @DisplayName("Should create minQty specification")
    void testMinQtySpecification() {
        spec = InventorySpecification.minQty(5);
        assertNotNull(spec);
    }

    @Test
    @DisplayName("Should handle null minQty parameter")
    void testMinQtySpecificationWithNull() {
        spec = InventorySpecification.minQty(null);
        assertNotNull(spec);
    }

    @Test
    @DisplayName("Should handle zero minQty parameter")
    void testMinQtySpecificationWithZero() {
        spec = InventorySpecification.minQty(0);
        assertNotNull(spec);
    }

    @Test
    @DisplayName("Should create maxPrice specification")
    void testMaxPriceSpecification() {
        spec = InventorySpecification.maxPrice(999.99);
        assertNotNull(spec);
    }

    @Test
    @DisplayName("Should handle null maxPrice parameter")
    void testMaxPriceSpecificationWithNull() {
        spec = InventorySpecification.maxPrice(null);
        assertNotNull(spec);
    }

    @Test
    @DisplayName("Should handle zero maxPrice parameter")
    void testMaxPriceSpecificationWithZero() {
        spec = InventorySpecification.maxPrice(0.0);
        assertNotNull(spec);
    }

    @Test
    @DisplayName("Should create name specification with special characters")
    void testNameSpecificationWithSpecialChars() {
        spec = InventorySpecification.name("Laptop%");
        assertNotNull(spec);
    }
}
