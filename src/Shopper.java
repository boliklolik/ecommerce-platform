public class Shopper {
    private String name;
    private double balance;

    public Shopper(String name, double balance) {
        setName(name);
        setBalance(balance);
    }

    public Shopper(String name) {
        this(name, 0);
    }

    public String getName() { return name; }
    public double getBalance() { return balance; }

    public void setName(String name) {
        if (name == null || name.length() == 0)
            throw new IllegalArgumentException("Name must not be empty");
        this.name = name;
    }

    public void setBalance(double balance) {
        if (balance < 0)
            throw new IllegalArgumentException("Balance cannot be negative");
        this.balance = balance;
    }

    public boolean pay(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public boolean hasMoreMoneyThan(Shopper other) {
        return balance > other.balance;
    }

    @Override
    public String toString() {
        return "Shopper{name=" + name + ", balance=" + balance + "}";
    }
}
