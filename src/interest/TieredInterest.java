package interest;
import interest.interfaces.InterestInterface;

public class TieredInterest implements InterestInterface {
    private double baseRate;
    private double bonusRate;
    private double threshold;

    public TieredInterest(double baseRate, double bonusRate, double threshold) {
        // precondition: baseRate < 0
        if (baseRate < 0) {
            throw new IllegalArgumentException("Base rate cannot be negative.");
        }
        // precondition: bonusRate < 0
        if (bonusRate < 0) {
            throw new IllegalArgumentException("Bonus rate cannot be negative.");
        }
        // precondition: threshold < 0
        if (threshold < 0) {
            throw new IllegalArgumentException("Threshold cannot be negative.");
        }
        this.baseRate = baseRate;
        this.bonusRate = bonusRate;
        this.threshold = threshold;
    }

    @Override
    public double calculate(double balance) {
        // precondition: balance <= 0
        if (balance <= 0) {
            return 0;
        }
        
        // calculate base interest
        double baseInterest = balance * baseRate;
        
        // calculate bonus interest if balance exceeds threshold
        if (balance <= threshold) {
            return baseInterest;
        }
        
        double amountAboveThreshold = balance - threshold;
        return baseInterest + (amountAboveThreshold * bonusRate);
    }
}
