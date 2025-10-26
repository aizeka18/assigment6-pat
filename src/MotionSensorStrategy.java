/**
 * Strategy based on accelerometer and step count data.
 * Works well for detecting walking or running using movement variance.
 */
public class MotionSensorStrategy implements ActivityStrategy {
    @Override
    public String detectActivity(ActivityData data) {
        int steps = data.getSteps();
        float var = data.getMotionVariance();

        if (steps < 10 && var < 0.2f) return "Resting";
        if (steps < 200 && var < 1.0f) return "Walking";
        if (steps >= 200 && var >= 1.0f) return "Running";
        return "Unknown";
    }

    @Override
    public float estimateCalories(ActivityData data) {
        // Basic estimation: 0.05 kcal per step (approximation)
        float kcalPerStep = 0.05f;
        float kcal = data.getSteps() * kcalPerStep;
        // Adjust for very short durations
        float durationFactor = Math.max(1f, data.getDurationSeconds() / 300f); // baseline: 5 minutes
        return kcal * durationFactor;
    }
}