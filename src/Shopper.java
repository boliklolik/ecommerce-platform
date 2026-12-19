public class Shopper {
    public static final double VIP_LIMIT = 500_000;
    private static int nextId = 1;

    private final int id;
    private String name;
    private String email;
    private String address;
    private double balance;
    private double totalSpent;

    public Shopper(String name, String email, String address, double balance) {
        this.id = nextId++;
        setName(name);
        setEmail(email);
        setAddress(address);
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        this.balance = balance;
    }

    public Shopper(String name, String email) {
        this(name, email, "Not set", 0.0);
    }

    public static boolean isValidEmail(String email) {
        if (email == null) {
            return false;
        }
        for (int i = 0; i < email.length(); i++) {
            if (email.charAt(i) == '@') {
                return true;
            }
        }
        return false;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }
    public double getBalance() { return balance; }
    public double getTotalSpent() { return totalSpent; }

    public void setName(String name) {
        if (name == null || name.length() == 0) {
            throw new IllegalArgumentException("Name must not be empty");
        }
        this.name = name;
    }

    public void setEmail(String email) {
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("E-mail must contain @");
        }
        this.email = email;
    }

    public void setAddress(String address) {
        if (address == null || address.length() == 0) {
            throw new IllegalArgumentException("Address must not be empty");
        }
        this.address = address;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive");
        }
        balance += amount;
    }

    public boolean canAfford(double amount) {
        return balance >= amount;
    }

    public boolean pay(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment must be positive");
        }
        if (!canAfford(amount)) {
            return false;
        }
        balance -= amount;
        totalSpent += amount;
        return true;
    }

    public void refund(double amount) {
        if (amount <= 0 || amount > totalSpent) {
            throw new IllegalArgumentException("Invalid refund amount");
        }
        balance += amount;
        totalSpent -= amount;
    }

    public boolean isVip() {
        return totalSpent >= VIP_LIMIT;
    }

    public boolean hasSpentMoreThan(Shopper other) {
        return totalSpent > other.totalSpent;
    }

    @Override
    public String toString() {
        return "Shopper{id=" + id + ", name=" + name + ", email=" + email
                + ", balance=" + balance + ", spent=" + totalSpent + ", vip=" + isVip() + "}";
    }
}
