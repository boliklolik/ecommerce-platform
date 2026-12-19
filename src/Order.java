public class Order {
    public static final String NEW = "NEW";
    public static final String PAID = "PAID";
    public static final String CANCELLED = "CANCELLED";

    private static final int MAX_ITEMS = 20;
    private static int nextId = 1000;

    private final int id;
    private final Shopper shopper;
    private final Product[] items = new Product[MAX_ITEMS];
    private int itemCount = 0;
    private String status = NEW;
    private String shippingAddress;
    private double chargedAmount;

    public Order(Shopper shopper) {
        this(shopper, shopper == null ? null : shopper.getAddress());
    }

    public Order(Shopper shopper, String shippingAddress) {
        if (shopper == null) {
            throw new IllegalArgumentException("Order needs a shopper");
        }
        this.id = nextId++;
        this.shopper = shopper;
        setShippingAddress(shippingAddress);
    }

    public int getId() { return id; }
    public Shopper getShopper() { return shopper; }
    public String getStatus() { return status; }
    public int getItemCount() { return itemCount; }
    public String getShippingAddress() { return shippingAddress; }

    public void setShippingAddress(String shippingAddress) {
        if (shippingAddress == null || shippingAddress.length() == 0) {
            throw new IllegalArgumentException("Shipping address must not be empty");
        }
        this.shippingAddress = shippingAddress;
    }

    public boolean addProduct(Product product) {
        return addProduct(product, 1);
    }

    public boolean addProduct(Product product, int quantity) {
        if (product == null || quantity <= 0) {
            throw new IllegalArgumentException("Need a product and a positive quantity");
        }
        if (!status.equals(NEW)) {
            System.out.println("  ! Order #" + id + " is " + status + ": items cannot be added");
            return false;
        }
        if (itemCount + quantity > MAX_ITEMS) {
            System.out.println("  ! Order #" + id + " is full");
            return false;
        }
        if (countOf(product) + quantity > product.getStock()) {
            System.out.println("  ! Not enough stock for " + product.getName());
            return false;
        }
        for (int i = 0; i < quantity; i++) {
            items[itemCount++] = product;
        }
        return true;
    }

    public double getTotal() {
        if (status.equals(PAID)) {
            return chargedAmount;
        }
        return calculateTotal();
    }

    private double calculateTotal() {
        double sum = 0;
        for (int i = 0; i < itemCount; i++) {
            sum += items[i].getPrice();
        }
        return sum;
    }

    public boolean checkout() {
        if (!status.equals(NEW)) {
            System.out.println("  ! Order #" + id + " is already " + status);
            return false;
        }
        if (itemCount == 0) {
            System.out.println("  ! Order #" + id + " is empty");
            return false;
        }
        for (int i = 0; i < itemCount; i++) {
            if (countOf(items[i]) > items[i].getStock()) {
                System.out.println("  ! Order #" + id + ": " + items[i].getName() + " is no longer available");
                return false;
            }
        }
        double total = calculateTotal();
        if (!shopper.pay(total)) {
            System.out.printf("  ! Order #%d: %s cannot pay %.2f KZT (balance %.2f KZT)%n",
                    id, shopper.getName(), total, shopper.getBalance());
            return false;
        }
        for (int i = 0; i < itemCount; i++) {
            items[i].removeStock(1);
        }
        chargedAmount = total;
        status = PAID;
        return true;
    }

    public boolean cancel() {
        if (status.equals(CANCELLED)) {
            System.out.println("  ! Order #" + id + " is already cancelled");
            return false;
        }
        if (status.equals(PAID)) {
            shopper.refund(chargedAmount);
            for (int i = 0; i < itemCount; i++) {
                items[i].addStock(1);
            }
        }
        status = CANCELLED;
        return true;
    }

    public boolean isMoreExpensiveThan(Order other) {
        return getTotal() > other.getTotal();
    }

    public void printSummary() {
        System.out.println("Order #" + id + " | " + shopper.getName() + " | " + status);
        for (int i = 0; i < itemCount; i++) {
            if (isFirstOccurrence(i)) {
                int qty = countOf(items[i]);
                System.out.printf("   %s x%d  %.2f KZT%n", items[i].getName(), qty, items[i].getPrice() * qty);
            }
        }
        System.out.printf("   Total: %.2f KZT | ship to: %s%n", getTotal(), shippingAddress);
    }

    @Override
    public String toString() {
        return "Order #" + id + " [" + status + "] " + shopper.getName() + ", "
                + itemCount + " item(s), total " + getTotal() + " KZT";
    }

    private int countOf(Product product) {
        int count = 0;
        for (int i = 0; i < itemCount; i++) {
            if (items[i] == product) {
                count++;
            }
        }
        return count;
    }

    private boolean isFirstOccurrence(int index) {
        for (int i = 0; i < index; i++) {
            if (items[i] == items[index]) {
                return false;
            }
        }
        return true;
    }
}
