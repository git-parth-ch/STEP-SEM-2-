import java.util.Scanner;
public class AreaofTriangle{
	public static void main(String[]args){
		Scanner input= new Scanner(System.in);
		System.out.print("Enter the height of the triangle in centimeter:");
		double height= input.nextDouble();
		System.out.println("Enter the base of the triangle in centimeter:");
		double base= input.nextDouble();
		double area= 1.0/2.0*base*height;
		double areainch=area*0.393701*0.393701;
		System.out.print("The area of Triangle in Centimeters is "+area+" cm^2 and area in inches is "+areainch+" inch^2");
	}
}