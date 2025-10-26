/**
 * Strategy that uses GPS-based data such as distance and speed.
 * Useful for running, walking, or cycling detection.
 */
public class GpsStrategy implements ActivityStrategy {
    @Override
    public String detectActivity(ActivityData data) {
        float dist = data.getDistanceKm();
        float durationHours = Math.max(1f, data.getDurationSeconds() / 3600f);
        float speedKmh = dist / durationHours;

        if (dist < 0.05f) return "Stationary";
        if (speedKmh < 6.0f) return "Walking";
        if (speedKmh < 15.0f) return "Running";
        return "Cycling";
    }

    @Override
    public float estimateCalories(ActivityData data) {
        // Rough calorie estimation depending on average speed
        float durationHours = data.getDurationSeconds() / 3600f;
        float dist = data.getDistanceKm();
        float speed = (durationHours > 0f) ? dist / durationHours : 0f;

        float kcalPerHour;
        if (speed < 6f) kcalPerHour = 200f;     // walking
        else if (speed < 15f) kcalPerHour = 600f; // running
        else kcalPerHour = 700f;                // cycling
        return kcalPerHour * durationHours;
    }
}