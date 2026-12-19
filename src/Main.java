public class Main {
    public static void main(String[] args) {
        Product laptop = new Product("Laptop", 450_000, 3);
        Product mouse = new Product("Mouse", 8_500, 1);
        Product notebook = new Product("Notebook", 1_200);
        notebook.setStock(50);

        Shopper aigerim = new Shopper("Aigerim", 600_000);
        Shopper timur = new Shopper("Timur", 10_000);
        Shopper dana = new Shopper("Dana");
        dana.setBalance(100_000);

        Order order1 = new Order(aigerim, laptop);
        Order order2 = new Order(timur, laptop, 2);
        Order order3 = new Order(dana, notebook, 10);

        Product[] products = {laptop, mouse, notebook};
        Shopper[] shoppers = {aigerim, timur, dana};
        Order[] orders = {order1, order2, order3};

        System.out.println("--- Before checkout ---");
        for (Product p : products) System.out.println(p);
        for (Shopper s : shoppers) System.out.println(s);
        for (Order o : orders) System.out.println(o);

        System.out.println("--- Checkout ---");
        for (Order o : orders) {
            System.out.println(o.getShopper().getName() + " paid: " + o.checkout());
        }

        System.out.println("--- After checkout ---");
        for (Product p : products) System.out.println(p);
        for (Shopper s : shoppers) System.out.println(s);
        for (Order o : orders) System.out.println(o);

        System.out.println("--- Comparing objects ---");
        Product sameLaptop = laptop;
        Product otherLaptop = new Product("Laptop", 450_000, 3);
        System.out.println("laptop == sameLaptop: " + (laptop == sameLaptop));
        System.out.println("laptop == otherLaptop: " + (laptop == otherLaptop));
        System.out.println("laptop cheaper than mouse: " + laptop.isCheaperThan(mouse));
        System.out.println("mouse cheaper than notebook: " + mouse.isCheaperThan(notebook));
        System.out.println("order2 more expensive than order1: " + order2.isMoreExpensiveThan(order1));
        System.out.println("order3 more expensive than order1: " + order3.isMoreExpensiveThan(order1));
        System.out.println("Aigerim has more money than Dana: " + aigerim.hasMoreMoneyThan(dana));
        System.out.println("Timur has more money than Dana: " + timur.hasMoreMoneyThan(dana));
    }
}
