package com.search.service.inventory.service;

import java.util.List;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.search.service.inventory.dto.InventoryRequest;
import com.search.service.inventory.dto.InventoryResponse;
import com.search.service.inventory.entity.Inventory;
import com.search.service.inventory.mapper.InventoryMapper;
import com.search.service.inventory.repository.InventoryRepository;
import com.search.service.inventory.specification.InventorySpecification;

import lombok.RequiredArgsConstructor;


@Service
public class InventoryService {

    private final InventoryRepository repo;

    public InventoryService(InventoryRepository repo) {
        this.repo = repo;
    }

    public InventoryResponse create(InventoryRequest r) {
        return InventoryMapper.toResponse(repo.save(InventoryMapper.toEntity(r)));
    }

    public List<InventoryResponse> getAll() {
        return repo.findAll().stream().map(InventoryMapper::toResponse).toList();
    }

    public InventoryResponse getById(Long id) {
        return InventoryMapper.toResponse(repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found")));
    }

    public InventoryResponse update(Long id, InventoryRequest r) {
        Inventory i = repo.findById(id).orElseThrow();
        i.setProductName(r.getProductName());
        i.setQuantity(r.getQuantity());
        i.setPrice(r.getPrice());
        return InventoryMapper.toResponse(repo.save(i));
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public List<InventoryResponse> search(String name, Integer minQty, Double maxPrice) {
        Specification<Inventory> spec =
                Specification.where(InventorySpecification.name(name))
                        .and(InventorySpecification.minQty(minQty))
                        .and(InventorySpecification.maxPrice(maxPrice));

        return repo.findAll(spec).stream().map(InventoryMapper::toResponse).toList();
    }
}