import java.util.Scanner;
public class Q5{
	public static void main (String [] args){
		Scanner input = new Scanner (System.in);
		
		System.out.println("Enter your age: ");
		int age = input.nextInt(); 
		
		if (age<18){
			System.out.println("The person's age is "+age+ " and cannot vote");
		}
		else{
			System.out.println("The person's age is "+age+ " and can vote");
		}
	}
}