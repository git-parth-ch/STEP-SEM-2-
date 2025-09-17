import java.util.Scanner;
public class Handshake{
	public static void main(String [] args){
		Scanner input=new Scanner(System.in);
		
		System.out.print("Enter the no. of Students: ");
		int students = input.nextInt();
		
		int handshake= (students*(students-1))/2;
		
		System.out.print("The number of possible handshakes is " +handshake);
	}
}
