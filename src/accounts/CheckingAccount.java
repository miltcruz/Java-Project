package accounts;

public class CheckingAccount extends Account {
    private double overdraftLimit;
    private double transactionFee;

    public CheckingAccount(String owner, double initialBalance, double overdraftLimit, double transactionFee) {
        // calls the constructor of the superclass (Account) to initialize the owner and initial balance
        super(owner, initialBalance);
        
        // precondition: overdraftLimit < 0
        if (overdraftLimit < 0) {
            throw new IllegalArgumentException("Overdraft limit cannot be negative.");
        }
        // precondition: transactionFee < 0
        if (transactionFee < 0) {
            throw new IllegalArgumentException("Transaction fee cannot be negative.");
        }
        this.overdraftLimit = overdraftLimit;
        this.transactionFee = transactionFee;
    }

    @Override
    public void withdraw(double amount) {
        // precondition: amount <= 0 
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        // precondition: balance - amount < -overdraftLimit
        if (balance - amount < -overdraftLimit) {
            throw new IllegalArgumentException("Withdrawal would exceed overdraft limit.");
        }

        // postcondition: balance = balance - amount - transactionFee
        balance -= (amount + transactionFee);
    }
}
