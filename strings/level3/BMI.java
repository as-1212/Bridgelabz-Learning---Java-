import java.util.Scanner;
class BMI {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[][] data = new double[10][2];
        for (int i = 0; i < 10; i++) {
            data[i][0] = input.nextDouble();
            data[i][1] = input.nextDouble();
        }
        String[][] result = computeAllBMI(data);
        displayResults(result);
    }
    public static String[][] computeAllBMI(double[][] data) {
        String[][] results = new String[10][4];
        for (int i = 0; i < 10; i++) {
            double weight = data[i][0];
            double height = data[i][1];
            String[] bmiData = calculateBMI(weight, height);
            results[i][0] = String.format("%.2f", height);
            results[i][1] = String.format("%.2f", weight);
            results[i][2] = bmiData[0];
            results[i][3] = bmiData[1];
        }
        return results;
    }
    public static String[] calculateBMI(double weight, double height) {
        height = height / 100;
        double bmi = weight / (height * height);
        String status;
        if (bmi <= 18.5) {
			status = "Underweight";
		}
        else if (bmi < 24.9 && bmi > 18.5) {
			status = "Normal";
		}
        else if (bmi < 39.9 && bmi > 25.0) {
			status = "Overweight";
		}
        else {
			status = "Obese";
		}
        return new String[]{String.format("%.2f", bmi), status};
    }
    public static void displayResults(String[][] results) {
        System.out.printf("%-10s %-10s %-10s %-15s\n", "Height", "Weight", "BMI", "Status");
        for (String[] row : results) {
            System.out.printf("%-10s %-10s %-10s %-15s\n", row[0], row[1], row[2], row[3]);
        }
    }
}
