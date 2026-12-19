public class Product {
    private static int nextId = 1;

    private final int id;
    private String name;
    private String category;
    private double price;
    private int stock;

    public Product(String name, String category, double price, int stock) {
        this.id = nextId++;
        setName(name);
        setCategory(category);
        setPrice(price);
        setStock(stock);
    }

    public Product(String name, double price) {
        this(name, "General", price, 0);
    }

    public static boolean isValidPrice(double price) {
        return price > 0;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public void setName(String name) {
        if (name == null || name.length() == 0) {
            throw new IllegalArgumentException("Product name must not be empty");
        }
        this.name = name;
    }

    public void setCategory(String category) {
        if (category == null || category.length() == 0) {
            throw new IllegalArgumentException("Category must not be empty");
        }
        this.category = category;
    }

    public void setPrice(double price) {
        if (!isValidPrice(price)) {
            throw new IllegalArgumentException("Price must be positive");
        }
        this.price = price;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }
        this.stock = stock;
    }

    public boolean isInStock() {
        return stock > 0;
    }

    public boolean hasStock(int quantity) {
        return stock >= quantity;
    }

    public void addStock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        stock += amount;
    }

    public void removeStock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (amount > stock) {
            throw new IllegalArgumentException("Not enough stock");
        }
        stock -= amount;
    }

    public void applyDiscount(double percent) {
        if (percent <= 0 || percent >= 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100");
        }
        price = price * (100 - percent) / 100;
    }

    public boolean isCheaperThan(Product other) {
        return price < other.price;
    }

    public double priceDifference(Product other) {
        if (price > other.price) {
            return price - other.price;
        }
        return other.price - price;
    }

    @Override
    public String toString() {
        return "Product{id=" + id + ", name=" + name + ", category=" + category
                + ", price=" + price + ", stock=" + stock + "}";
    }
}
