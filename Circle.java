public class Circle {
    public static void main(String[] args) {
        // Given radius
        double radius = 5.5;

        // Formulas
        double perimeter = 2 * radius * Math.PI;
        double area = radius * radius * Math.PI;

        // Display results
        System.out.println("Radius: " + radius);
        System.out.println("Perimeter (Circumference): " + perimeter);
        System.out.println("Area: " + area);
    }
}
