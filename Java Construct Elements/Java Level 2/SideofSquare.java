import java.util.Scanner;
public class SideofSquare{
	public static void main(String[]args){
		Scanner input=new Scanner(System.in);
		
		System.out.print("Enter the Perimeter of the Square: ");
		double perimeter=input.nextDouble();
		
		double side= perimeter/4;
		
		System.out.println("The side of thr Square with the Perimeter"+perimeter+" is" +side+" cm");
	}
}
		