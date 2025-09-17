import java.util.Scanner;
public class Q6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double[] heights = new double[11];
        double sum = 0.0;
        
        System.out.println("Enter the heights of 11 football players:");
        for (int i = 0; i < 11; i++) {
            heights[i] = input.nextDouble();
            sum += heights[i];
        }
      
        double meanHeight = sum / 11;
        
        System.out.println("Mean height of the football team: " + meanHeight);
        
    }
}
