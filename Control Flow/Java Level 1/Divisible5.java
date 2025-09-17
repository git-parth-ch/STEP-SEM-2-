import java.util.Scanner;
public class Divisible5{
	public static void main(String []args){
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter any integer to check the Divisibility: ");
		int num=input.nextInt();
		
		if (num%5==0){System.out.print("The Number "+num+" is divisible by 5");
		}
		else {System.out.print("The Number "+num+"is not divisible by 5");
	}
	}
}