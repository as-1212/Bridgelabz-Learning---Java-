import java.util.Scanner;
class EmployeeBonus {
	//input the array elements
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] salaries = new double[10];
        double[] yearsOfService = new double[10];
        double[] bonuses = new double[10];
        double[] newSalaries = new double[10];
        double totalBonus = 0;
        double totalOldSalary = 0;
        double totalNewSalary = 0;
        for (int i = 0; i < 10; i++) {
            while (true) {
                System.out.print("Enter salary of employee " + (i + 1) + ": ");
                salaries[i] = input.nextDouble();
                System.out.println("Enter years of service of employee " + (i + 1) + ": ");
                yearsOfService[i] = input.nextDouble();               
                if (salaries[i] > 0 && yearsOfService[i] >= 0) {
					break;
				}
                else {
                    System.out.println("Invalid input.");
                }
            }
        }
        // Calculating the bonus, new salary, and total salary and displaying them
        for (int i = 0; i < 10; i++) {
            double bonus = (yearsOfService[i] > 5) ? salaries[i] * 0.05 : salaries[i] * 0.02;
            bonuses[i] = bonus;
            newSalaries[i] = salaries[i] + bonus;
            totalBonus += bonus;
            totalOldSalary += salaries[i];
            totalNewSalary += newSalaries[i];
        }
        System.out.println("Total bonus payout: " + totalBonus);
        System.out.println("Total old salary: " + totalOldSalary);
        System.out.println("Total new salary: " + totalNewSalary);
    }
}
