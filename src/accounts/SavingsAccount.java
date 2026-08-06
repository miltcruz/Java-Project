package accounts;

public class SavingsAccount extends Account {
    private int withdrawalLimit;
    private int withdrawalsMade;

    public SavingsAccount(String owner, double initialBalance, int withdrawalLimit) {
        // calls the constructor of the superclass (Account) to initialize the owner and initial balance
        super(owner, initialBalance);

        // precondition: withdrawalLimit <= 0
        if (withdrawalLimit <= 0) {
            throw new IllegalArgumentException("Withdrawal limit must be positive.");
        }
        // postcondition: withdrawalLimit = withdrawalLimit
        this.withdrawalLimit = withdrawalLimit;
        this.withdrawalsMade = 0;
    }

    @Override
    public void withdraw(double amount) {
        // precondition: amount <= 0 
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        // precondition: withdrawalsMade >= withdrawalLimit
        if (withdrawalsMade >= withdrawalLimit) {
            throw new IllegalArgumentException("Maximum number of withdrawals exceeded.");
        }
        // precondition: balance - amount < 0
        if (balance - amount < 0) {
            throw new IllegalArgumentException("Insufficient funds.");
        }

        // postcondition: balance = balance - amount
        balance -= amount;
        withdrawalsMade++;
    }

    @Override
    public String toString() {
        return String.format("SavingsAccount[owner=%s, balance=%.2f, withdrawalLimit=%d, withdrawalsMade=%d]", 
                owner, balance, withdrawalLimit, withdrawalsMade);
    }
}
