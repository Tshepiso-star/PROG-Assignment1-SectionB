package com.mycompany.footwear;

public class Boots extends Footwear {
    private boolean waterproof;

    public Boots(String id, String brand, double price, int stock, boolean waterproof) {
        super(id, brand, price, stock);
        this.waterproof = waterproof;
    }

    public boolean isWaterproof() { return waterproof; }
    public void setWaterproof(boolean waterproof) { this.waterproof = waterproof; }

    @Override
    public String toString() {
        return super.toString() + " | Waterproof: " + (waterproof ? "Yes" : "No");
    }
}
