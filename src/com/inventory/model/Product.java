package com.inventory.model;

public class Product {
    private String name;
    private int quantity;
    private double price;
    private int threshold;

    public Product(String name, int quantity, double price) {
        this(name, quantity, price, Constants.DEFAULT_THRESHOLD);
    }

    public Product(String name, int quantity, double price, int threshold) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Invalid name");
        if (quantity < 0) throw new IllegalArgumentException("Quantity cannot be negative");
        if (price <= 0) throw new IllegalArgumentException("Price must be > 0");

        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.threshold = threshold;
    }

    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
    public int getThreshold() { return threshold; }

    public void addStock(int qty) {
        if (qty <= 0) throw new IllegalArgumentException("Invalid quantity");
        quantity += qty;
    }

    public void removeStock(int qty) {
        if (qty <= 0 || qty > quantity)
            throw new IllegalArgumentException("Invalid removal quantity");
        quantity -= qty;
    }
}