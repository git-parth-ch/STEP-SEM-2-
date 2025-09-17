import java.util.Scanner;
public class LbtoKg{
	public static void main(String [] args){
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter the weight in Pounds: ");
		double pounds=input.nextDouble();
		
		double kilogram=pounds/2.2;
		
		System.out.print("he weight of the person in pound is" +pounds+ " and in kg is "+kilogram+"kgs.");
	}
}