import java.util.Scanner;
public class Q2{
	public static void main(String[]args){
		Scanner input = new Scanner (System.in);
		
		System.out.print("Enter the salary of the employee: ");
		double salary = input.nextDouble();
		System.out.print("Enter the year of service of the employee: ");
		double year= input.nextDouble();
		
		if (year <= 5){
			System.out.print("Bonus:0 ");	
		} else {
			System.out.print("Bonus:"+ salary*0.05);
		}
	}
}
		