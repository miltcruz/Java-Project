package accounts;

public class Account {
    protected String owner;
    protected double balance;

    protected Account(String owner, double initialBalance) {
        // precondition: owner == null or owner.isEmpty()
        if (owner == null || owner.isEmpty()) {
            throw new IllegalArgumentException("Owner name cannot be null or empty.");
        }
        // precondition: initialBalance < 0
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }

        this.owner = owner;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        // precondition: amount <= 0 
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }

        // postcondition: balance = balance + amount
        balance += amount;
    }

    public void withdraw(double amount) {
        // precondition: amount <= 0 
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        // precondition: balance - amount < 0
        if (balance - amount < 0) {
            throw new IllegalArgumentException("Insufficient funds.");
        }

        // postcondition: balance = balance - amount
        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return String.format("Account[owner=%s, balance=%.2f]", owner, balance);
    }
}
