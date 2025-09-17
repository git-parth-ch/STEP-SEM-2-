import java.util.Scanner;
public class Q12 {
    public static double[] calculateTrigonometricFunctions(double angle) {
        double radians = Math.toRadians(angle); 
        double sine = Math.sin(radians);
        double cosine = Math.cos(radians);
        double tangent = Math.tan(radians);

        return new double[]{sine, cosine, tangent};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter angle in degrees: ");
        double angle = input.nextDouble();
        double[] trigValues = calculateTrigonometricFunctions(angle);

        System.out.printf("Sine of %.2f° = %.4f%n", angle, trigValues[0]);
        System.out.printf("Cosine of %.2f° = %.4f%n", angle, trigValues[1]);
        System.out.printf("Tangent of %.2f° = %.4f%n", angle, trigValues[2]);
    }
}
