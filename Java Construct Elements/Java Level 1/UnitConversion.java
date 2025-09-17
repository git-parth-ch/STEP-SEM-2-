import java.util.Scanner;

public class UnitConversion{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter the height in Centimeters: ");
		double height= input.nextDouble();
		double heightinch= height/2.54;
		double heightfeet= heightinch/12;
		System.out.print("Your Height in cm is" + height + " while in feet is " + heightfeet + " and inches is" + heightinch);
	}
}