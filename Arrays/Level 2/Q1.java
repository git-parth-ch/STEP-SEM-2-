import java.util.Scanner;
public class Q1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        final int EMPLOYEE_COUNT = 10;
        double[] salary = new double[EMPLOYEE_COUNT];
        double[] yearsOfService = new double[EMPLOYEE_COUNT];
        double totalOldSalary = 0, totalNewSalary = 0, totalBonus = 0;

        for (int i = 0; i < EMPLOYEE_COUNT; i++) {
            System.out.print("Enter salary for employee " + (i + 1) + ": ");
            salary[i] = input.nextDouble();
            System.out.print("Enter years of service for employee " + (i + 1) + ": ");
            yearsOfService[i] = input.nextDouble();
        }

        System.out.println("\nEmployee Salary Details:");
        System.out.printf("%-15s %-15s %-15s %-15s\n", "Old Salary", "Years", "Bonus", "New Salary");
        
        for (int i = 0; i < EMPLOYEE_COUNT; i++) {
            double bonus = salary[i] * (yearsOfService[i] > 5 ? 0.05 : 0.02);
            double newSalary = salary[i] + bonus;
            
            totalOldSalary += salary[i];
            totalNewSalary += newSalary;
            totalBonus += bonus;
            
            System.out.printf("%-15.2f %-15.1f %-15.2f %-15.2f\n", salary[i], yearsOfService[i], bonus, newSalary);
        }
        
        System.out.println("\nTotal Old Salary: " + totalOldSalary);
        System.out.println("Total Bonus Payout: " + totalBonus);
        System.out.println("Total New Salary: " + totalNewSalary);
    }
}
