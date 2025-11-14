package com.pluralsight;

public class Drink {
    private double price;
    private String size;

    // Prices based on the "Other Products" table
    public Drink(String size) {
        this.size = size;
        switch (size.toLowerCase()) {
            case "small":
                this.price = 2.00;
                break;
            case "medium":
                this.price = 2.50;
                break;
            case "large":
                this.price = 3.00;
                break;
            default:
                // Handle unknown sizes gracefully
                this.price = 0.00;
                this.size = "Unknown";
        }
    }

    public double getPrice() { return price; }
    public String getSize() { return size; }

    public String getSummary() {
        return String.format("%s Drink ($%.2f)", size, price);
    }
}
