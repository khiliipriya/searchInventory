package com.search.service.inventory.mapper;

import org.springframework.stereotype.Component;

import com.search.service.inventory.dto.InventoryRequest;
import com.search.service.inventory.dto.InventoryResponse;
import com.search.service.inventory.entity.Inventory;

@Component
public class InventoryMapper {

    public static Inventory toEntity(InventoryRequest r) {
        Inventory i = new Inventory();
        i.setProductName(r.getProductName());
        i.setQuantity(r.getQuantity());
        i.setPrice(r.getPrice());
        return i;
    }

    public static InventoryResponse toResponse(Inventory i) {
        return new InventoryResponse(
                i.getId(),
                i.getProductName(),
                i.getQuantity(),
                i.getPrice()
        );
    }
}