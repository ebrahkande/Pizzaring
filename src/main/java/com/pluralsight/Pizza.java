package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class Pizza {

    // --- ATTRIBUTES ---
    private int size; // 8, 12, or 16 inches [cite: 23]
    private String crustType; // thin, regular, thick, or cauliflower [cite: 23]
    private boolean stuffedCrust; // Whether the crust is stuffed [cite: 24]

    // We use List<String> for now; this will change to List<Topping> later.
    private List<String> meats; // Premium toppings [cite: 23]
    private List<String> cheeses; // Premium toppings [cite: 23]
    private List<String> regularToppings; // Regular toppings [cite: 23]
    private List<String> sauces;

    private double price; // Keeps track of the total price of this pizza


    // --- CONSTRUCTOR ---
    public Pizza(int size, String crustType) {
        this.size = size;
        this.crustType = crustType;
        this.stuffedCrust = false; // Default is not stuffed

        // Initialize topping lists
        this.meats = new ArrayList<>();
        this.cheeses = new ArrayList<>();
        this.regularToppings = new ArrayList<>();
        this.sauces = new ArrayList<>();

        // Calculate and set the initial base price (Placeholder logic)
        this.price = calculateBasePrice(size, crustType);
    }


    // --- ADDER METHODS (Simplified using String placeholders) ---
    // NOTE: This will be refactored to use the Topping class in the next milestone.

    public void addMeat(String meatName, double cost) {
        this.meats.add(meatName);
        this.price += cost;
    }

    public void addCheese(String cheeseName, double cost) {
        this.cheeses.add(cheeseName);
        this.price += cost;
    }

    public void addRegularTopping(String toppingName, double cost) {
        this.regularToppings.add(toppingName);
        this.price += cost;
    }

    public void addSauce(String sauceName) {
        this.sauces.add(sauceName);
        // Sauces are included
    }


    // --- CALCULATION/UTILITY METHODS ---

    // Placeholder to calculate the starting base price based on size and crust type.
    private double calculateBasePrice(int size, String crustType) {
        // Based on the price table  (thin/regular crust)
        if (size == 8) return 8.50;
        if (size == 12) return 12.00;
        if (size == 16) return 16.50;
        return 0.0; // Failsafe
    }

    public double getPrice() {
        return price;
    }

    // Returns a detailed string summary of the pizza for the order display/receipt.
    public String getSummary() {
        // Use String.format for clean currency formatting
        String summary = String.format("%d\" %s Crust Pizza (Total: $%.2f)",
                size, crustType, price);

        if (stuffedCrust) {
            summary += " | Stuffed Crust";
        }

        // Detailed list of ingredients
        summary += "\n    Meats: " + (meats.isEmpty() ? "None" : String.join(", ", meats));
        summary += "\n    Cheeses: " + (cheeses.isEmpty() ? "None" : String.join(", ", cheeses));
        summary += "\n    Veggies/Other: " + (regularToppings.isEmpty() ? "None" : String.join(", ", regularToppings));
        summary += "\n    Sauces: " + (sauces.isEmpty() ? "None" : String.join(", ", sauces));

        return summary;
    }


    // --- GETTERS and SETTERS ---

    public int getSize() { return size; }
    public String getCrustType() { return crustType; }
    public boolean isStuffedCrust() { return stuffedCrust; }

    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }
}
