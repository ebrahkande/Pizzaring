package com.pluralsight;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Order {
    // Attributes
    private List<Pizza> pizzas;
    private List<Drink> drinks;
    private List<GarlicKnots> garlicKnots;

    private double totalPrice;
    private String timestamp; // Used for receipt file name

    // Constructor
    public Order() {
        this.pizzas = new ArrayList<>();
        this.drinks = new ArrayList<>();
        this.garlicKnots = new ArrayList<>();
        this.totalPrice = 0.0;

        // Format the current time for the receipt file name
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-hhmmss"));
    }

    // Adder Methods
    public void addPizza(Pizza pizza) {
        this.pizzas.add(pizza);
        this.totalPrice += pizza.getPrice();
    }

    public void addDrink(Drink drink) {
        this.drinks.add(drink);
        this.totalPrice += drink.getPrice();
    }

    public void addGarlicKnots(GarlicKnots knots) {
        this.garlicKnots.add(knots);
        this.totalPrice += knots.getPrice();
    }

    // Calculation Methods
    public boolean checkValidity() {
        // If there is at least one pizza, the order is valid.
        if (!pizzas.isEmpty()) {
            return true;
        }

        // If there are zero pizzas, check for drinks or knots.
        if (!drinks.isEmpty() || !garlicKnots.isEmpty()) {
            return true;
        }

        return false;
    }

    public double getTotal() {
        return totalPrice;
    }

    public String getOrderSummary() {
        StringBuilder summary = new StringBuilder();

        summary.append("--- Order Details ---\n");

        // 1. List Pizzas
        if (pizzas.isEmpty()) {
            summary.append("Pizzas: None\n");
        } else {
            summary.append("Pizzas:\n");
            for (int i = 0; i < pizzas.size(); i++) {
                // Indent subsequent lines of the pizza summary
                summary.append(String.format("  [%d] %s\n", i + 1, pizzas.get(i).getSummary().replace("\n", "\n      ")));
            }
        }

        // 2. List Other Products
        if (!drinks.isEmpty() || !garlicKnots.isEmpty()) {
            summary.append("\nOther Products:\n");
            for (Drink drink : drinks) {
                summary.append(String.format("  - %s\n", drink.getSummary()));
            }
            for (GarlicKnots knots : garlicKnots) {
                summary.append(String.format("  - %s\n", knots.getSummary()));
            }
        }

        summary.append(String.format("\n==============================\n"));
        summary.append(String.format("Order Total: $%.2f\n", totalPrice));
        summary.append(String.format("==============================\n"));

        return summary.toString();
    }

    // Getters
    public String getTimestamp() { return timestamp; }
    public List<Pizza> getPizzas() { return pizzas; }
    public List<Drink> getDrinks() { return drinks; }
    public List<GarlicKnots> getGarlicKnots() { return garlicKnots; }
}
