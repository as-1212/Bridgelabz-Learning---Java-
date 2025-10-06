import java.util.Scanner;
class BMIcalculation {
    public static void main(String[] args) {
		//input the weight and height
        Scanner input = new Scanner(System.in);
        System.out.println("Enter weight(in kg): ");
        double weight = input.nextDouble();
        System.out.println("Enter height(in cm): ");
        double height = input.nextDouble();
        // Converting height from cm to m
        height = height / 100;
        double bmi = weight / (height * height);
        System.out.println("BMI is: " + bmi);
        if (bmi <= 18.4) {
            System.out.println("Underweight");
        } 
		else if (bmi > 18.5 && bmi < 24.9) {
            System.out.println("Normal weight");
        } 
		else if (bmi >= 25.0 && bmi < 39.9) {
            System.out.println("Overweight");
        } 
		else if (bmi >= 40.0) {
            System.out.println("Obesity");
        }
		else {
			System.out.println("invalid input!");
		}
    }
}
