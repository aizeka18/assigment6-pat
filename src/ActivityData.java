/**
 * Represents the input data collected by the fitness tracker.
 * It includes sensor readings such as heart rate, steps, distance, etc.
 * Immutable class for safety and simplicity.
 */
public final class ActivityData {
    private final int heartRate;          // Heart rate (beats per minute)
    private final int steps;              // Number of steps during the session
    private final float distanceKm;       // Distance covered in kilometers
    private final int durationSeconds;    // Duration of the activity in seconds
    private final float motionVariance;   // Motion variance (from accelerometer data)

    public ActivityData(int heartRate, int steps, float distanceKm, int durationSeconds, float motionVariance) {
        this.heartRate = heartRate;
        this.steps = steps;
        this.distanceKm = distanceKm;
        this.durationSeconds = durationSeconds;
        this.motionVariance = motionVariance;
    }

    public int getHeartRate() { return heartRate; }
    public int getSteps() { return steps; }
    public float getDistanceKm() { return distanceKm; }
    public int getDurationSeconds() { return durationSeconds; }
    public float getMotionVariance() { return motionVariance; }
}