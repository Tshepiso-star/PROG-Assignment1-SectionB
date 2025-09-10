
package com.mycompany.footwear;


public class Sneakers extends Footwear {
    private String style;

    public Sneakers(String id, String brand, double price, int stock, String style) {
        super(id, brand, price, stock);
        this.style = style;
    }

    public String getStyle() { return style; }
    public void setStyle(String style) { this.style = style; }

    @Override
    public String toString() {
        return super.toString() + " | Style: " + style;
    }
}


