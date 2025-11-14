package com.pluralsight;


public class Application {
    // The main method where JVM starts execution.
    public static void main(String[] args) {
        // Create an instance of UserInterface and the application loop
        UserInterface ui = new UserInterface();
        ui.run();
    }
}
