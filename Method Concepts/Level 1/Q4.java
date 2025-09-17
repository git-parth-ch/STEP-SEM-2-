import java.util.Scanner;
public class Q4 {
    public static int calculateRounds(double side1, double side2, double side3) {
        double perimeter = side1 + side2 + side3;
        return (int)Math.round(5000 / perimeter);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
		
        System.out.print("Enter side 1 in meters: ");
        double s1 = input.nextDouble();
		
        System.out.print("Enter side 2 in meters: ");
        double s2 = input.nextDouble();
		
        System.out.print("Enter side 3 in meters: ");
        double s3 = input.nextDouble();
		
        int rounds = calculateRounds(s1, s2, s3);
		
        System.out.println("The athlete must complete " + rounds + " rounds to run 5 km.");
    }
}
