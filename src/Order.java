public class Order {
    private Shopper shopper;
    private Product product;
    private int quantity;
    private boolean paid;

    public Order(Shopper shopper, Product product, int quantity) {
        if (shopper == null || product == null)
            throw new IllegalArgumentException("Shopper and product are required");
        this.shopper = shopper;
        this.product = product;
        setQuantity(quantity);
    }

    public Order(Shopper shopper, Product product) {
        this(shopper, product, 1);
    }

    public Shopper getShopper() { return shopper; }
    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public boolean isPaid() { return paid; }

    public void setQuantity(int quantity) {
        if (quantity <= 0 || paid)
            throw new IllegalArgumentException("Quantity must be positive and order not paid");
        this.quantity = quantity;
    }

    public double getTotal() {
        return product.getPrice() * quantity;
    }

    public boolean checkout() {
        if (paid || product.getStock() < quantity || !shopper.pay(getTotal())) {
            return false;
        }
        product.setStock(product.getStock() - quantity);
        paid = true;
        return true;
    }

    public boolean isMoreExpensiveThan(Order other) {
        return getTotal() > other.getTotal();
    }

    @Override
    public String toString() {
        return "Order{shopper=" + shopper.getName() + ", product=" + product.getName()
                + ", quantity=" + quantity + ", total=" + getTotal() + ", paid=" + paid + "}";
    }
}
