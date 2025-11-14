🍕 PIZZARING Point-of-Sale System
This project is a console-based Point-of-Sale (POS) application developed for PIZZA-licious, a custom pizza shop. It is designed to automate and manage the process of taking customer orders, calculating complex pricing based on size and toppings, and generating permanent records for each transaction.
The application leverages Object-Oriented Programming (OOP) principles to model the core entities of the business, including Pizza, Topping, and Order, ensuring a scalable and maintainable codebase.

✨ Features
The PIZZA-licious POS system provides a full ordering and checkout experience:
Custom Pizza Creation: Customers can order pizzas in three sizes (8", 12", 16") with a choice of four crust types (thin, regular, thick, or cauliflower).
Layered Topping Logic: Supports regular and premium (Meats and Cheeses) toppings, including complex pricing for extra premium toppings and an option for stuffed crust.
Order Validation: Enforces a business rule requiring that orders with zero pizzas must include a drink or garlic knots.
Persistence: Upon checkout, the application generates a detailed receipt, which is saved to a local receipts/ folder. Each file is uniquely named by the transaction date and time (e.g., yyyyMMdd-hhmmss.txt).
Product Flexibility: Customers can add individual pizzas, drinks, and garlic knots to their order.

💻 Application Screens
The application guides the user through distinct screens, managed by the UserInterface class.
1. Home Screen
The initial screen allows the user to start a new order or exit the application.
2. Order Menu
The main transaction screen displays the current order total and allows the user to add items or proceed to checkout.
3. Add Pizza Flow
The user is prompted step-by-step to select size, crust, stuffed crust, and then loop through adding custom toppings and sauces.
4. Checkout
The final screen displays the complete order summary and total cost, requiring confirmation before the receipt is saved.
