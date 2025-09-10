
package com.mycompany.footwear;


public class Footwear {
    private String id;
    private String brand;
    private double price;
    private int stock;

    // Constructor
    public Footwear(String id, String brand, double price, int stock) {
        this.id = id;
        this.brand = brand;
        this.price = price;
        this.stock = stock;
    }

    // Getters and Setters (Encapsulation)
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    @Override
    public String toString() {
        return String.format("%-5s %-10s R%-8.2f %d units", id, brand, price, stock);
    }
}


