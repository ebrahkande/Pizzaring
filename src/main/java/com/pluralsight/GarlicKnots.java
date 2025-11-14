package com.pluralsight;

public class GarlicKnots {
    // Price from the "Other Products" table
    private final double PRICE = 1.50;

    public GarlicKnots() {
        // No customization needed, just a fixed price product
    }

    public double getPrice() { return PRICE; }

    public String getSummary() {
        return String.format("Garlic Knots ($%.2f)", PRICE);
    }
}
