/**
 * Demonstration of the Strategy pattern.
 * Shows how the FitnessTracker can switch between different algorithms at runtime.
 */
public class Main {
    public static void main(String[] args) {
        ActivityData sample = new ActivityData(
                135,    // heartRate
                500,    // steps
                3.2f,   // distance in km
                1800,   // duration in seconds (30 min)
                1.5f    // motion variance
        );

        // Strategy 1: Heart rate-based analysis (user weight = 70 kg)
        FitnessTracker tracker = new FitnessTracker(new HeartRateStrategy(70f));
        System.out.println("Using HeartRateStrategy:");
        System.out.println("Detected: " + tracker.detectActivity(sample));
        System.out.printf("Calories estimate: %.1f kcal%n", tracker.estimateCalories(sample));

        // Switch to Motion Sensor-based analysis
        tracker.setStrategy(new MotionSensorStrategy());
        System.out.println("\nUsing MotionSensorStrategy:");
        System.out.println("Detected: " + tracker.detectActivity(sample));
        System.out.printf("Calories estimate: %.1f kcal%n", tracker.estimateCalories(sample));

        // Switch to GPS-based analysis
        tracker.setStrategy(new GpsStrategy());
        System.out.println("\nUsing GpsStrategy:");
        System.out.println("Detected: " + tracker.detectActivity(sample));
        System.out.printf("Calories estimate: %.1f kcal%n", tracker.estimateCalories(sample));
    }
}