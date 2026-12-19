public class Main {

    public static void main(String[] args) {

        System.out.println("=== 1. Products ===");
        Product laptop = new Product("Laptop Pro 14", "Electronics", 450_000, 3);
        Product phone = new Product("Smartphone X", "Electronics", 320_000, 5);
        Product mouse = new Product("Wireless Mouse", "Accessories", 8_500, 1);
        Product notebook = new Product("Notebook A5", 1_200);
        notebook.addStock(50);

        Product[] catalog = {laptop, phone, mouse, notebook};
        for (Product p : catalog) {
            System.out.println(p);
        }

        System.out.println("\n=== 2. Shoppers ===");
        Shopper aigerim = new Shopper("Aigerim", "aigerim@mail.kz", "Astana, Kabanbay Batyr 1", 600_000);
        Shopper timur = new Shopper("Timur", "timur@mail.kz", "Almaty, Abay 10", 50_000);
        Shopper dana = new Shopper("Dana", "dana@mail.kz");
        dana.setAddress("Karaganda, Bukhar Zhyrau 5");
        dana.deposit(800_000);

        Shopper[] shoppers = {aigerim, timur, dana};
        for (Shopper s : shoppers) {
            System.out.println(s);
        }

        System.out.println("\n=== 3. Getters, setters, validation ===");
        System.out.println("Laptop price before: " + laptop.getPrice());
        laptop.setPrice(430_000);
        System.out.println("Laptop price after setPrice: " + laptop.getPrice());
        phone.applyDiscount(10);
        System.out.printf("Smartphone after 10 percent discount: %.2f KZT%n", phone.getPrice());

        double badPrice = -5;
        if (Product.isValidPrice(badPrice)) {
            laptop.setPrice(badPrice);
        } else {
            System.out.println("Price " + badPrice + " rejected: it must be positive");
        }

        String badEmail = "timur.mail.kz";
        if (Shopper.isValidEmail(badEmail)) {
            timur.setEmail(badEmail);
        } else {
            System.out.println("E-mail " + badEmail + " rejected: it must contain @");
        }
        System.out.println("Timur's e-mail is still " + timur.getEmail());

        System.out.println("\n=== 4. Orders ===");

        Order order1 = new Order(aigerim);
        order1.addProduct(laptop);
        order1.addProduct(mouse);
        order1.addProduct(notebook, 3);
        order1.printSummary();

        Order order2 = new Order(timur);
        order2.addProduct(mouse);
        order2.addProduct(notebook);

        System.out.println("\nAigerim pays:");
        System.out.println("  checkout -> " + order1.checkout());
        order1.printSummary();

        System.out.println("\nTimur pays (the mouse was sold to Aigerim):");
        System.out.println("  checkout -> " + order2.checkout());

        System.out.println("\nTimur tries to buy a smartphone with 50000 KZT:");
        Order order3 = new Order(timur);
        order3.addProduct(phone);
        System.out.println("  checkout -> " + order3.checkout());

        System.out.println("\nDana buys 2 smartphones:");
        Order order4 = new Order(dana, "Astana, Mangilik El 12");
        order4.addProduct(phone, 2);
        System.out.println("  checkout -> " + order4.checkout());
        order4.printSummary();

        System.out.println("\nTimur buys 2 notebooks, then cancels:");
        Order order5 = new Order(timur);
        order5.addProduct(notebook, 2);
        order5.checkout();
        System.out.printf("  after payment: balance %.2f KZT, notebooks in stock: %d%n",
                timur.getBalance(), notebook.getStock());
        order5.cancel();
        System.out.printf("  after cancel:  balance %.2f KZT, notebooks in stock: %d%n",
                timur.getBalance(), notebook.getStock());
        System.out.println("  second cancel -> " + order5.cancel());

        System.out.println("\n=== 5. Comparing objects ===");

        Product sameLaptop = laptop;
        Product otherLaptop = new Product("Laptop Pro 14", "Electronics", 430_000, 3);
        System.out.println("laptop == sameLaptop:  " + (laptop == sameLaptop));
        System.out.println("laptop == otherLaptop: " + (laptop == otherLaptop));

        System.out.println("laptop cheaper than phone? " + laptop.isCheaperThan(phone));
        System.out.println("mouse cheaper than phone?  " + mouse.isCheaperThan(phone));
        System.out.printf("price difference laptop/phone: %.2f KZT%n", laptop.priceDifference(phone));
        System.out.println("Most expensive product: " + findMostExpensive(catalog).getName());

        Order[] orders = {order1, order2, order3, order4, order5};
        System.out.println("order4 more expensive than order1? " + order4.isMoreExpensiveThan(order1));
        System.out.println("All orders:");
        for (Order o : orders) {
            System.out.println("  " + o);
        }

        System.out.println("Dana spent more than Aigerim? " + dana.hasSpentMoreThan(aigerim));
        Shopper top = findTopShopper(shoppers);
        System.out.println("Top shopper: " + top.getName());
        for (Shopper s : shoppers) {
            System.out.println("  " + s);
        }

        System.out.println("\n=== 6. Stock after all orders ===");
        for (Product p : catalog) {
            System.out.println(p);
        }
    }

    static Product findMostExpensive(Product[] products) {
        Product best = products[0];
        for (Product p : products) {
            if (best.isCheaperThan(p)) {
                best = p;
            }
        }
        return best;
    }

    static Shopper findTopShopper(Shopper[] shoppers) {
        Shopper top = shoppers[0];
        for (Shopper s : shoppers) {
            if (s.hasSpentMoreThan(top)) {
                top = s;
            }
        }
        return top;
    }
}
