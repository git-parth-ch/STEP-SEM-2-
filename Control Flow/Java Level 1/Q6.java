import java.util.Scanner;
public class Q6{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter any number: ");
		int num = input.nextInt();
		
		if (num==0){
			System.out.println("The entered integer is 0");
		}
		else if (num<0){
			System.out.println("The entered integer is negative");
		}
		else{
			System.out.println("The entered integer is positive");
		}
	}
}
		