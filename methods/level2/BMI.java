import java.util.Scanner;
class BMI {
    public static double calculateBMI(double weight, double heightCm) {
        double heightM = heightCm / 100;
        return weight / (heightM * heightM);
    }
    public static String determineStatus(double bmi) {
        if (bmi < 18.5) {
			return "Underweight";
		}
        else if (bmi < 24.9) {
			return "Normal";
		}
        else if (bmi < 29.9) {
			return "Overweight";
		}
        else {
			return "Obese";
		}
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[][] data = new double[10][3];
        String[] status = new String[10];
        for (int i = 0; i < 10; i++) {
            System.out.println("Enter weight (kg) of person " + (i + 1) + ": ");
            data[i][0] = input.nextDouble();
            System.out.println("Enter height (cm) of person " + (i + 1) + ": ");
            data[i][1] = input.nextDouble();
            data[i][2] = calculateBMI(data[i][0], data[i][1]);
            status[i] = determineStatus(data[i][2]);
        }
        System.out.println("Weight\tHeight\tBMI\t\tStatus");
        for (int i = 0; i < 10; i++) {
            System.out.printf("%.2f\t%.2f\t%.2f\t%s\n", data[i][0], data[i][1], data[i][2], status[i]);
        }
    }
}
