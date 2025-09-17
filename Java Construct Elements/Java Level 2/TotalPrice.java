import java.util.Scanner;
public class TotalPrice{
	public static void main(String[]args){
		Scanner input =new Scanner(System.in);
		System.out.print("Enter the unit price of the item:");
		double unitprice= input.nextDouble();
		System.out.print("Enter the number of item(s):");
		double items=input.nextDouble();
		double total=unitprice*items;
		System.out.print("The total purchase price is INR "+total+ " if the quantity is "+items+ " and unit price is INR "+ unitprice);
	}
}