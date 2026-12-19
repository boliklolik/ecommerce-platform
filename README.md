# E-commerce Platform (Assignment 1, CS 2155 OOP in Java)

Subject area: E-commerce platform. Classes: Product, Shopper, Order.
Written for JDK 21 and IntelliJ IDEA. No external libraries.

## UML class diagrams

```
Product
- id: int
- name: String
- category: String
- price: double
- stock: int
+ Product(String, String, double, int)
+ Product(String, double)
+ isValidPrice(double): boolean
+ getId(): int, getName(): String, getCategory(): String, getPrice(): double, getStock(): int
+ setName(String): void, setCategory(String): void, setPrice(double): void, setStock(int): void
+ isInStock(): boolean
+ hasStock(int): boolean
+ addStock(int): void
+ removeStock(int): void
+ applyDiscount(double): void
+ isCheaperThan(Product): boolean
+ priceDifference(Product): double
+ toString(): String

Shopper
- id: int
- name: String
- email: String
- address: String
- balance: double
- totalSpent: double
+ Shopper(String, String, String, double)
+ Shopper(String, String)
+ isValidEmail(String): boolean
+ getters and setters for name, email, address (getters also for id, balance, totalSpent)
+ deposit(double): void
+ canAfford(double): boolean
+ pay(double): boolean
+ refund(double): void
+ isVip(): boolean
+ hasSpentMoreThan(Shopper): boolean
+ toString(): String

Order
- id: int
- shopper: Shopper
- items: Product[]
- itemCount: int
- status: String
- shippingAddress: String
- chargedAmount: double
+ Order(Shopper)
+ Order(Shopper, String)
+ getters, setShippingAddress(String): void
+ addProduct(Product): boolean
+ addProduct(Product, int): boolean
+ getTotal(): double
+ checkout(): boolean
+ cancel(): boolean
+ isMoreExpensiveThan(Order): boolean
+ printSummary(): void
+ toString(): String
```

Relations: a Shopper places many Orders; an Order contains many Products.

## Requirements checklist

| Requirement | Where |
|---|---|
| Create classes | Product.java, Shopper.java, Order.java |
| Constructors | Two per class; the short one calls the full one with this(...) |
| Attributes | Private fields, plus static id counters |
| Methods | addStock, applyDiscount, deposit, pay, refund, addProduct, checkout, cancel, ... |
| Getters and setters | In every class; setters validate and throw IllegalArgumentException |
| Instances in main | Main.java: 4 products, 3 shoppers, 5 orders |
| Output to console | toString(), printSummary(), println, printf |
| Compare objects | ==, isCheaperThan, isMoreExpensiveThan, hasSpentMoreThan, findMostExpensive, findTopShopper |

The output of the program is saved in output.txt.

## Run in IntelliJ IDEA

1. File > New > Project: Java, IntelliJ build system, JDK 21.
2. Copy the four .java files from the src folder into the project's src folder.
3. Open Main.java and press the green Run button.

## Push to GitHub

1. Create a GitHub account, then create an empty repository (no README) named ecommerce-platform.
2. In the project folder run:

```
git init
git add .
git commit -m "Assignment 1: e-commerce platform"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/ecommerce-platform.git
git push -u origin main
```

3. Paste the repository link into the text field of the assignment.

## Questions for the defense

- Why are the fields private? Any code could put the object into an invalid state (price = -5). Changes go through setters that validate.
- Why is there no setId() and no setStatus()? id is final and is set once in the constructor. The status changes only through checkout() and cancel(), so money and stock stay consistent.
- What is static int nextId? One counter shared by all objects of the class. Every new object takes the next number as its id.
- What does this(...) do in the short constructors? It calls the full constructor, so the initialisation is written once.
- Where is overloading? Order.addProduct(Product) and addProduct(Product, int), and the two constructors in each class.
- What are isValidPrice and isValidEmail? Static methods, like Student.isValidGpa in the lecture. They let Main check a value before calling the setter.
- == or content? == compares references. laptop == otherLaptop is false although the data is equal, because they are two objects. In Order.countOf we need the same object, so == is correct.
- Why are Product objects shared between orders? An Order keeps references to Product objects, so when one order takes the last item, the other order sees the changed stock at checkout.
