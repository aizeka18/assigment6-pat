/**
 * A concrete strategy based on heart rate data.
 * Useful when accurate heart rate information is available.
 */
public class HeartRateStrategy implements ActivityStrategy {
    private final float userWeightKg; // user’s weight affects calorie calculation

    public HeartRateStrategy(float userWeightKg) {
        this.userWeightKg = userWeightKg;
    }

    @Override
    public String detectActivity(ActivityData data) {
        int hr = data.getHeartRate();
        if (hr <= 60) return "Resting";
        if (hr <= 100) return "Light activity";
        if (hr <= 140) return "Moderate activity";
        if (hr <= 180) return "Vigorous activity";
        return "High intensity";
    }

    @Override
    public float estimateCalories(ActivityData data) {
        // Simple calorie estimation formula based on heart rate and duration
        float durationMin = data.getDurationSeconds() / 60f;
        float hr = data.getHeartRate();
        float kcal = (((hr * 0.63f) + (userWeightKg * 0.1988f) + 55.0969f) * durationMin) / 4.184f;
        return Math.max(0f, kcal); // prevent negative values
    }
}