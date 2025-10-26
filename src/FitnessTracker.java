/**
 * Context class that holds a reference to the chosen strategy.
 * The behavior of this class can change dynamically at runtime
 * by switching to another strategy.
 */
public class FitnessTracker {
    private ActivityStrategy strategy;

    public FitnessTracker(ActivityStrategy initialStrategy) {
        this.strategy = initialStrategy;
    }

    // Allows switching the strategy at runtime
    public void setStrategy(ActivityStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Strategy must not be null");
        }
        this.strategy = strategy;
    }

    // Delegates detection logic to the chosen strategy
    public String detectActivity(ActivityData data) {
        return strategy.detectActivity(data);
    }

    // Delegates calorie estimation logic to the chosen strategy
    public float estimateCalories(ActivityData data) {
        return strategy.estimateCalories(data);
    }
}