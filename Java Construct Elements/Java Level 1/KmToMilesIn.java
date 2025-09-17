import java.util.Scanner;

public class KmToMilesIn {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); 
        System.out.print("Enter distance in kilometers: ");
        double km = input.nextDouble(); 
        double miles = 1.6 * km;
        System.out.println("The total miles is " + miles + " miles for the given " + km + " km.");
        input.close();
    }
}


		