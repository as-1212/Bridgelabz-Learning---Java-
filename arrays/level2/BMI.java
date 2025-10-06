import java.util.Scanner;
class BMI {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //input the persons and their height and weight
        System.out.println("Enter the number of persons: ");
        int n = input.nextInt();
        double[] height = new double[n];
        double[] weight = new double[n];
        double[] bmi = new double[n];
        String[] status = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter details for person " + (i + 1) + ":");
            System.out.println("Enter height (in meters): ");
            height[i] = input.nextDouble();
            System.out.println("Enter weight (in kilograms): ");
            weight[i] = input.nextDouble();
            // Calculating BMI
            bmi[i] = weight[i] / (height[i] * height[i]);
            if (bmi[i] < 18.5) {
                status[i] = "Underweight";
            } 
			else if (bmi[i] < 24.9) {
                status[i] = "Normal";
            } 
			else if (bmi[i] < 39.9) {
                status[i] = "Overweight";
            } 
			else {
                status[i] = "Obese";
            }
        }
        // Displaying results
        System.out.println("BMI and Weight of Each Person:");
        System.out.printf("\n","Person","\n","Height","\n","Weight","\n","BMI","\n","Status","\n");
        for (int i = 0; i < n; i++) {
            System.out.println((i + 1), height[i], weight[i], bmi[i], status[i]);
        }
    }
}
