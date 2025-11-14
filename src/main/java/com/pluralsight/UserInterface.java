package com.pluralsight;

import java.util.InputMismatchException;
import java.util.Scanner;

public class UserInterface {
    private Scanner inputScanner;
    private Order currentOrder;

    // Constructor
    public UserInterface() {
        this.inputScanner = new Scanner(System.in);
    }

    // Application Flow
    public void run() {
        int choice;
        do {
            showHomeScreen(); // Home Screen
            choice = getUserInput();

            if (choice == 1) {
                this.currentOrder = new Order(); // Start a new order
                System.out.println("\n--- New Order Started ---");
                processOrderLoop();
            } else if (choice == 0) {
                System.out.println("\n Thank you for using PIZZARING! Goodbye."); // Exit
                break;
            } else {
                System.out.println(" Invalid choice. Please try again.");
            }
        } while (choice != 0);

        this.inputScanner.close();
    }

    private void processOrderLoop() {
        int choice;
        do {
            showOrderMenu(); // Order Screen
            choice = getUserInput();

            switch (choice) {
                case 1:
                    addPizzaToOrder();
                    break;
                case 2:
                    addDrinkToOrder();
                    break;
                case 3:
                    addGarlicKnotsToOrder();
                    break;
                case 4:
                    checkout(this.currentOrder);
                    return; // Go back to Home Screen after checkout
                case 0:
                    cancelOrder();
                    return; // Go back to Home Screen after cancellation
                default:
                    System.out.println(" Invalid choice. Please try again.");
            }
        } while (true);
    }

    // Menu Method
    private void showHomeScreen() {
        System.out.println("\n=========================================");
        System.out.println("  Welcome to PIZZARING Point-of-Sale!  ");
        System.out.println("=========================================");
        System.out.println("1) New Order");
        System.out.println("0) Exit");
        System.out.print("Enter choice: ");
    }

    private void showOrderMenu() {
        System.out.println("\n--- Current Order ---");
        System.out.printf("Total Items: %d | Total Cost: $%.2f\n",
                currentOrder.getPizzas().size() + currentOrder.getDrinks().size() + currentOrder.getGarlicKnots().size(),
                currentOrder.getTotal());
        System.out.println("---------------------");
        System.out.println("1) Add Pizza");
        System.out.println("2) Add Drink");
        System.out.println("3) Add Garlic Knots");
        System.out.println("4) Checkout");
        System.out.println("0) Cancel Order (Deletes Order)");
        System.out.print("Enter choice: ");
    }

    // Order Item Creation Stubs
    private void addPizzaToOrder() {
        System.out.println("\n--- Starting New Pizza Customization (Stub) ---");
        // Placeholder Pizza creation
        Pizza newPizza = new Pizza(12, "regular");
        newPizza.addMeat("Pepperoni", 2.00);
        newPizza.addSauce("marinara");
        currentOrder.addPizza(newPizza);
        System.out.println("Added default 12\" Pepperoni Pizza.");
    }

    private void addDrinkToOrder() {
        System.out.println("\n--- Add Drink (Stub) ---");
        // Placeholder Drink creation (using size from the Drink constructor)
        Drink newDrink = new Drink("Medium");
        currentOrder.addDrink(newDrink);
        System.out.println("Added " + newDrink.getSummary());
    }

    private void addGarlicKnotsToOrder() {
        System.out.println("\n--- Add Garlic Knots (Stub) ---");
        // Placeholder Garlic Knots creation
        GarlicKnots newKnots = new GarlicKnots();
        currentOrder.addGarlicKnots(newKnots);
        System.out.println("Added " + newKnots.getSummary());
    }

    // Check Out Method
    private void checkout(Order order) {
        System.out.println("\n--- CHECKOUT ---");

        if (!order.checkValidity()) {
            System.out.println(" Order is EMPTY or INVALID. Cannot checkout. Returning to Order Menu.");
            return;
        }

        System.out.println(order.getOrderSummary());

        System.out.println("1) Confirm (Create Receipt)");
        System.out.println("0) Cancel (Return to Order Menu)");
        System.out.print("Enter choice: ");

        int confirmChoice = getUserInput();

        if (confirmChoice == 1) {
            ReceiptWriter.saveReceipt(order);
        } else {
            System.out.println("Checkout cancelled. Returning to Order Menu.");
        }
    }

    private void cancelOrder() {
        this.currentOrder = null;
        System.out.println("\n Order cancelled and deleted. Returning to Home Screen.");
    }

    // Helper Method: Input Handling
    private int getUserInput() {
        while (true) {
            try {
                if (inputScanner.hasNextInt()) {
                    return inputScanner.nextInt();
                } else {
                    System.out.println(" Invalid input. Please enter a number.");
                    inputScanner.next();
                    System.out.print("Enter choice: ");
                }
            } catch (InputMismatchException e) {
                System.out.println(" Invalid input format.");
                inputScanner.next();
                System.out.print("Enter choice: ");
            }
        }
    }
}