/**
 * Strategy interface defining the behavior for detecting activity type
 * and estimating calories based on sensor data.
 * Each algorithm implements this interface differently.
 */
public interface ActivityStrategy {
    /**
     * Detects the type of activity from the given data.
     * @return a readable label such as "Walking", "Running", etc.
     */
    String detectActivity(ActivityData data);

    /**
     * Estimates burned calories during the activity.
     * @return estimated calories in kcal
     */
    float estimateCalories(ActivityData data);
}