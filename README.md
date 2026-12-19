# E-commerce Platform (Assignment 1)

Java console project for the course CS 2155 Object-Oriented Programming (Java).

## Subject area

E-commerce Platform: Product, Shopper, Order.

## Classes

| Class | Purpose |
|---|---|
| Product | An item for sale (name, price, stock) |
| Shopper | A customer with a wallet (name, balance) |
| Order | A purchase: a shopper buys a quantity of one product, checkout takes money and stock |
| Main | Creates objects, prints them, compares them |

## What is implemented

- classes with constructors (including constructor chaining with this(...))
- private attributes, getters and setters (with validation)
- methods (pay, checkout, getTotal, isCheaperThan, isMoreExpensiveThan, hasMoreMoneyThan, ...)
- toString()
- objects created in main, printed to console and compared (==, isCheaperThan, isMoreExpensiveThan, hasMoreMoneyThan)

## How to run

1. Open the folder in IntelliJ IDEA (File -> Open).
2. Open src/Main.java and press the green Run button.

Or from the terminal (JDK required):

```
cd src
javac *.java
java Main
```

Author: Sarsimbayev Bolat, group ST-2606
