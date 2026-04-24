package com.search.service.inventory.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import java.util.List;
import com.search.service.inventory.dto.InventoryRequest;
import com.search.service.inventory.dto.InventoryResponse;
import com.search.service.inventory.service.InventoryService;


@RestController
@RequestMapping("/api/v1/inventories")
// @RequiredArgsConstructor
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
    this.service = service;
}

    @PostMapping
    public InventoryResponse create(@RequestBody InventoryRequest r) {
        return service.create(r);
    }

    @GetMapping
    public List<InventoryResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public InventoryResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public InventoryResponse update(@PathVariable Long id,
                                    @RequestBody InventoryRequest r) {
        return service.update(id, r);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Deleted";
    }

    @GetMapping("/search")
    public List<InventoryResponse> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer minQty,
            @RequestParam(required = false) Double maxPrice) {

        return service.search(name, minQty, maxPrice);
    }
}