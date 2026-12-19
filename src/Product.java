public class Product {
    private String name;
    private double price;
    private int stock;

    public Product(String name, double price, int stock) {
        setName(name);
        setPrice(price);
        setStock(stock);
    }

    public Product(String name, double price) {
        this(name, price, 0);
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public void setName(String name) {
        if (name == null || name.length() == 0)
            throw new IllegalArgumentException("Name must not be empty");
        this.name = name;
    }

    public void setPrice(double price) {
        if (price <= 0)
            throw new IllegalArgumentException("Price must be positive");
        this.price = price;
    }

    public void setStock(int stock) {
        if (stock < 0)
            throw new IllegalArgumentException("Stock cannot be negative");
        this.stock = stock;
    }

    public boolean isCheaperThan(Product other) {
        return price < other.price;
    }

    @Override
    public String toString() {
        return "Product{name=" + name + ", price=" + price + ", stock=" + stock + "}";
    }
}
