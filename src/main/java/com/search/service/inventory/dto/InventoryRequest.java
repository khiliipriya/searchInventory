package com.search.service.inventory.dto;

public class InventoryRequest {

    private String productName;
    private int quantity;
    private double price;

    // Default constructor
    public InventoryRequest() {
    }

    // Parameterized constructor (optional but useful)
    public InventoryRequest(String productName, int quantity, double price) {
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    // Getter & Setter for productName
    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    // Getter & Setter for quantity
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Getter & Setter for price
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}