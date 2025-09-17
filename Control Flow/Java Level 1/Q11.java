import java.util.Scanner;
public class Q11 {
    public static void main(String[] args) {

        double total = 0.0;
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Enter a number (0 or negative to end): ");
            double value = scanner.nextDouble();


            if (value <= 0) {
                break;
            }

            total += value;
        }

        System.out.println("The total sum of the entered numbers is: " + total);
    }
}
