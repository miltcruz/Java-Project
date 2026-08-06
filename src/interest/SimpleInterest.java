package interest;
import interest.interfaces.InterestInterface;

public class SimpleInterest implements InterestInterface {
    private double ratePercent;
    private double timeYears;

    public SimpleInterest(double ratePercent, double timeYears) {
        // precondition: ratePercent < 0
        if (ratePercent < 0) {
            throw new IllegalArgumentException("Rate cannot be negative.");
        }
        // precondition: timeYears < 0
        if (timeYears < 0) {
            throw new IllegalArgumentException("Time cannot be negative.");
        }
        this.ratePercent = ratePercent;
        this.timeYears = timeYears;
    }

    @Override
    public double calculate(double balance) {
        // precondition: balance < 0
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative.");
        }
        
        // Simple Interest = (P x T x R) / 100, where R is a percentage and T is time in years.
        return (balance * timeYears * ratePercent) / 100;
    }
}