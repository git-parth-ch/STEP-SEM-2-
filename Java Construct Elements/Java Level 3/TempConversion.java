import java.util.Scanner;
public class TempConversion{
	public static void main(String[]args){
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter the Temperature in celsius: ");
		double celsius = input.nextDouble();
		
		double fahreneit= (celsius*9.0/5.0)+32;
		
		System.out.print("The "+celsius+" C is"+fahreneit+"F");
	}
}
		
