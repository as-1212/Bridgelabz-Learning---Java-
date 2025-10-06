import java.util.Scanner;
class StudentGrades {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Input the array elements
        System.out.println("Enter the number of students: ");
        int numStudents = input.nextInt();
        double[][] marks = new double[numStudents][3];
        double[] percentages = new double[numStudents];
        String[] grades = new String[numStudents];
        //calculating marks,percentage and grade of students
        for (int i = 0; i < numStudents; i++) {
            while (true) {
                System.out.println("Enter marks:" + (i + 1) + ": ");
                marks[i][0] = input.nextDouble();
                marks[i][1] = input.nextDouble();
                marks[i][2] = input.nextDouble();
                if (marks[i][0] >= 0 && marks[i][1] >= 0 && marks[i][2] >= 0) {
					break;
				}
                else {
                    System.out.println("Invalid input.");
                }
            }
            percentages[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3;
            if (percentages[i] >= 80) {
				grades[i] = "A";
			}
            else if (percentages[i] >= 70 && percentages[i] < 79) {
				grades[i] = "B";
			}
            else if (percentages[i] >= 60 && percentages[i] < 69) {
				grades[i] = "C";
			}
			else if (percentages[i] >= 50 && percentages[i] < 59) {
				grades[i] = "D";
			}
			else if (percentages[i] >= 40 && percentages[i] < 49) {
				grades[i] = "E";
			}
            else {
				grades[i] = "R";
			}
        }
        //Displaying results
        for (int i = 0; i < numStudents; i++) {
            System.out.println("Student " + (i + 1) + " Marks: " + marks[i][0] + ", " + marks[i][1] + ", " + marks[i][2] + ", Percentage: " + percentages[i] + "%, Grade: " + grades[i]);
        }
    }
}
