import java.util.Scanner;
public class DivChocolates{
	public static void main(String [] args){
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter the no. of children: ");
		int children= input.nextInt();
		System.out.print("Enter the no. of chocolates: ");
		int chocolates= input.nextInt();
		
		int DivChocolates= chocolates/children;
		int remchocolates= chocolates%children;
		
		System.out.print("The number of chocolates each child gets is" +DivChocolates+ "and the number of remaining chocolates are"+remchocolates);
	}
}

		
