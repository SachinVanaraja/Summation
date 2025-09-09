public class AverageSpeed {
    public static void main(String[] args) {
        // Given data
        double kilometers = 14.0;
        double minutes = 45.0;
        double seconds = 30.0;

        // Convert distance: kilometers to miles
        double miles = kilometers / 1.6;

        // Convert time: minutes + seconds -> hours
        double hours = (minutes + seconds / 60.0) / 60.0;

        // Calculate average speed
        double averageSpeed = miles / hours;

        // Display result
        System.out.println("Average speed in miles per hour: " + averageSpeed);
    }
}
