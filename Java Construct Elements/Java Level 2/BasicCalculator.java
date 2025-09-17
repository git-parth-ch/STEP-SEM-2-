import java.util.Scanner;
public class BasicCalculator{
	public static void main (String[]args){
		Scanner input=new Scanner(System.in);
		System.out.print("Enter num1 and num2");
		double num1=input.nextDouble();
		double num2=input.nextDouble();
		double sum= num1+num2;
		double sub=num1-num2;
		double div= num1/num2;
		double multiplication =num1*num2;
		System.out.print("The addition, subtraction, multiplication and division value of 2 numbers "+num1+" and " +num2+" is" +sum+","+sub+","+multiplication+"and "+div);
	}
}