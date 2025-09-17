import java.util.Scanner;
public class ConversionTemp{
	public static void main (String[]args){
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter the Temprature in Fahreneit: ");
		double fahreneit= input.nextDouble();
		
		double celsius= (fahreneit-32.0)*5.0/9.0;
		
		System.out.print("The "+fahreneit+" F is"+celsius+"C");
	}
}
