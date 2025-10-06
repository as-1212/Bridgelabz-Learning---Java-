import java.util.Random;
class Bonus {
    public static double[][] generateSalaryAndService(int numEmployees) {
        Random rand = new Random();
        double[][] data = new double[numEmployees][2];
        for (int i = 0; i < numEmployees; i++) {
            data[i][0] = 10000 + rand.nextInt(90000);
            data[i][1] = 1 + rand.nextInt(10);
        }
        return data;
    }
    public static double[][] calculateNewSalaryAndBonus(double[][] data) {
        int numEmployees = data.length;
        double[][] newData = new double[numEmployees][2];
        for (int i = 0; i < numEmployees; i++) {
            double salary = data[i][0];
            int service = (int) data[i][1];
            double bonus;
            if (service > 5) {
                bonus = 0.05 * salary;
            } 
			else {
                bonus = 0.02 * salary;
            }
            double newSalary = salary + bonus;
            newSalary = Math.round(newSalary * 100.0) / 100.0;
            bonus = Math.round(bonus * 100.0) / 100.0;
            newData[i][0] = newSalary;
            newData[i][1] = bonus;
        }
        return newData;
    }
    public static void displayData(double[][] oldData, double[][] newData) {
        double totalOldSalary = 0;
        double totalNewSalary = 0;
        double totalBonus = 0;
        System.out.println("Emp\tOld Salary\tYears of Service\tNew Salary\tBonus");
        for (int i = 0; i < oldData.length; i++) {
            System.out.print((i + 1) + "\t");
            System.out.print((int) oldData[i][0] + "\t\t");
            System.out.print((int) oldData[i][1] + "\t\t\t");
            System.out.print((int) newData[i][0] + "\t\t");
            System.out.println((int) newData[i][1]);
            totalOldSalary += oldData[i][0];
            totalNewSalary += newData[i][0];
            totalBonus += newData[i][1];
        }
        System.out.println("\nTotal Old Salary: " + (int) totalOldSalary);
        System.out.println("Total New Salary: " + (int) totalNewSalary);
        System.out.println("Total Bonus Amount: " + (int) totalBonus);
    }
    public static void main(String[] args) {
        int numEmployees = 10;
        double[][] oldData = generateSalaryAndService(numEmployees);
        double[][] newData = calculateNewSalaryAndBonus(oldData);
        displayData(oldData, newData);
    }
}
