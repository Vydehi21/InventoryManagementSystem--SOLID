package com.inventory.model.service;

import com.inventory.model.Product;
import com.inventory.model.valuation.*;
import java.util.*;

public class InventoryService {
    private Map<String, Product> map = new HashMap<>();
    private ReorderService reorder;

    public InventoryService(ReorderService r) {
        this.reorder = r;
    }

    public void add(Product p) {
        if (p == null) throw new IllegalArgumentException("Product cannot be null");
        if (map.containsKey(p.getName()))
            throw new IllegalArgumentException("Product already exists");
        map.put(p.getName(), p);
    }

    public void update(String name, int qty) {
        Product p = get(name);
        p.addStock(qty);
    }

    public void delete(String name) {
        if (!map.containsKey(name))
            throw new NoSuchElementException("Product not found");
        map.remove(name);
    }

    public String remove(String name, int qty) {
        Product p = get(name);
        p.removeStock(qty);
        return reorder.process(p);
    }

    public Product get(String name) {
        Product p = map.get(name);
        if (p == null) throw new NoSuchElementException("Product not found");
        return p;
    }

    public List<Product> all() {
        return new ArrayList<>(map.values());
    }

    public double value(ValuationStrategy s) {
        return s.calculateValue(all());
    }
}