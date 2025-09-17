import java.util.Scanner;

public class UniversityDiscount {
	public static void main (String [] args){
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter the fee: ");
		double fee = input.nextDouble();
		
		System.out.print("Enter the Discount Percent: ");
		double discountpercent = input.nextDouble();
		double universityDiscount= fee*discountpercent/100;
		double Discountedfee= fee-universityDiscount;
		System.out.print("The discount amount is INR " + universityDiscount + "and final discounted fee is INR "+ Discountedfee);
	}
}
