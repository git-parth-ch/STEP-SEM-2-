import java.util.Scanner;

public class DoubleOpt {
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);

        
        System.out.print("Enter double a: ");
        double a = Scanner.nextDouble();
        System.out.print("Enter double b: ");
        double b = Scanner.nextDouble();
        System.out.print("Enter double c: ");
        double c = Scanner.nextDouble();

        double result1 = a + b * c;  
        double result2 = a * b + c;  
        double result3 = c + a / b;  
        double result4 = a % b + c;  
		
        System.out.println("The results of Double Operations are: " + result1 + ", " + result2 + ", " + result3 + ", " + result4);

    }
}
