import java.util.Scanner;
public class SwapNos{
	public static void main(String[]args){
		Scanner input=new Scanner(System.in);
		
		System.out.print("Enter the two Numbers: ");
		double num1=input.nextDouble();
		double num2=input.nextDouble();
		
		double t;
		
		t=num1;
		num1=num2;
		num2=t;
		
		System.out.print("The swapped numbers are" +num1+ " and "+ num2);
	}
}

	
