import java.util.Scanner;
class BMI2D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Input array elements
        System.out.println("Enter the number: ");
        int numPersons = input.nextInt();
        double[][] personData = new double[numPersons][3];
        String[] weightStatus = new String[numPersons];
        //Calculating the BMI
        for (int i = 0; i < numPersons; i++) {
            while (true) {
                System.out.println("Enter weight of person " + (i + 1) + ": ");
                personData[i][0] = input.nextDouble();
                System.out.println("Enter height of person " + (i + 1) + ": ");
                personData[i][1] = input.nextDouble();
                if (personData[i][0] > 0 && personData[i][1] > 0) { 
					break;
				}
                else {
                    System.out.println("Invalid input.");
                }
            }
            personData[i][2] = personData[i][0] / (personData[i][1] * personData[i][1]);
            if (personData[i][2] < 18.5) {
				weightStatus[i] = "Underweight";
			}
            else if (personData[i][2] >= 18.5 && personData[i][2] <= 24.9) {
				weightStatus[i] = "Normal";
			}
            else if (personData[i][2] >= 25 && personData[i][2] <= 39.9) {
				weightStatus[i] = "Overweight";
			}
            else {
				weightStatus[i] = "Obese";
			}
        }
		// displaying results
        for (int i = 0; i < numPersons; i++) {
            System.out.println("Person " + (i + 1) + " - Height: " + personData[i][1] + "m, Weight: " + personData[i][0] + "kg, BMI: " + personData[i][2] + ", Status: " + weightStatus[i]);
        }
    }
}
