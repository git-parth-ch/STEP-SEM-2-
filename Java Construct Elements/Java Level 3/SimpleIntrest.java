import java.util.Scanner;
public class SimpleIntrest{
	public static void main(String[]args){
		Scanner input=new Scanner(System.in);
		
		System.out.print("Enter the Principal Amount: ");
		double principal=input.nextDouble();
		System.out.print("Enter the Rate of Intrest: ");
		double rate=input.nextDouble();
		System.out.print("Enter the Time Period : ");
		double time=input.nextDouble();
		
		double Intrest =principal*rate*time/100;
		
		System.out.print("The Simple Interest is " +Intrest+ " for Principal "+principal+ ", Rate of Interest "+rate+ " and Time"+ time);
	}
}
