package com.search.service.inventory.specification;

import org.springframework.data.jpa.domain.Specification;

import com.search.service.inventory.entity.Inventory;

public class InventorySpecification {

    public static Specification<Inventory> name(String name) {
        return (r, q, cb) ->
                name == null ? null :
                        cb.like(r.get("productName"), "%" + name + "%");
    }

    public static Specification<Inventory> minQty(Integer q) {
        return (r, cq, cb) ->
                q == null ? null :
                        cb.greaterThanOrEqualTo(r.get("quantity"), q);
    }

    public static Specification<Inventory> maxPrice(Double p) {
        return (r, cq, cb) ->
                p == null ? null :
                        cb.lessThanOrEqualTo(r.get("price"), p);
    }
}