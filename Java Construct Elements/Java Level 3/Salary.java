import java.util.Scanner;
public class Salary{
	public static void main(String[]args){
		Scanner input =new Scanner(System.in);
		
		System.out.print("Enter the Salary: ");
		double salary= input.nextDouble();
		System.out.print("Enter the Bonus: ");
		double bonus= input.nextDouble();
		
		double income=salary+bonus;
		
		System.out.print("The salary is INR "+salary+ "and bonus is INR" +bonus+". Hence Total Income is INR " +income);
	}
}
