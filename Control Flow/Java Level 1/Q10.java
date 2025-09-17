import java.util.Scanner;
public class Q10 {
    public static void main(String[] args) {
		
        double total = 0.0;
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number (0 to end): ");
        double value = input.nextDouble();

        while (value != 0) {
            total += value;
            System.out.print("Enter a number (0 to end): ");
            value = input.nextDouble();
        }
		
        System.out.println("The total sum of the entered numbers is: " + total);
    }
}
