import java.util.Scanner;
public class TotalRounds{
	public static void main(String [] args){
	Scanner input = new Scanner(System.in);
	
	System.out.print("Enter the 1st side of the Triangular Park in m: ");
    double a = input.nextDouble();
    System.out.print("Enter the 2nd side of the Triangular Park in m: ");
    double b = input.nextDouble();
    System.out.print("Enter the 3rd side of the Triangular Park in m: ");
    double c = input.nextDouble();
		
	double rounds= 5000.00/(a+b+c);
	
	System.out.print("The total number of rounds the athlete will run is" +rounds+ "to complete 5 km");
	}
}


	
	
	
