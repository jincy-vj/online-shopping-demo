# Online Shopping Demo - Spring Boot

A simple **Spring Boot 4 application** demonstrating **Gang of Four (GoF) design patterns** in the context of an **online shopping system**.  
This project is designed for training and demo purposes, showing how design patterns can be applied in a real Spring application.

---

## **Project Overview**

This application allows users to:

- Add products to an **in-memory shopping cart**
- Place an order and pay
- Apply discounts automatically
- Notify observers when orders are placed

All output is printed to the console. No database or frontend is required. The focus is on **pattern implementation and clean design**.

---

## **Design Patterns Used**

### **Creational Pattern**
- **Factory Method**: Creates products (e.g., Clothing, Electronics) dynamically without exposing concrete classes.

### **Structural Patterns**
- **Composite**: ShoppingCart aggregates CartItem objects.
- **Decorator**: Applies discounts to the entire cart.

### **Behavioral Patterns**
- **Strategy**: Payment strategy (e.g., CardPayment) allows flexible payment processing.
- **Command**: PlaceOrderCommand encapsulates order placement logic.
- **Observer**: Spring events notify listeners when orders are placed.

---

## **How to Run**

1. Clone the repository:

```bash
git clone <YOUR_REPO_URL>
cd online-shopping-demo

2.Build and run the application:
./mvnw spring-boot:run

3. Add products to the cart (example):
POST http://localhost:8080/cart/add/Clothing

4.Place an order:
POST http://localhost:8080/order/place
