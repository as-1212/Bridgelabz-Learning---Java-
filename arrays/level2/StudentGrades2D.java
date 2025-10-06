import java.util.Scanner;
class StudentGrades2D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //input the students
        System.out.println("Enter the number of students: ");
        int n = input.nextInt();
        int[][] marks = new int[n][3];
        double[] percentages = new double[n];
        String[] grades = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter marks for Student" + (i + 1) + ":");
            System.out.println("Physics:");
            marks[i][0] = input.nextInt();
            System.out.println("Chemistry:");
            marks[i][1] = input.nextInt();
            System.out.println("Maths:");
            marks[i][2] = input.nextInt();
        }
        //Calculating percentage and grade
        for (int i = 0; i < n; i++) {
            int totalMarks = marks[i][0] + marks[i][1] + marks[i][2];
            percentages[i] = (totalMarks / 300.0) * 100;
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
        // Display the results
        System.out.println("Results:");
        System.out.println("\n","Student","\n","Physics","\n","Chemistry","\n","Maths","\n","Grade","\n");
        for (int i = 0; i < n; i++) {
            System.out.println("\n",(i + 1),"\n",marks[i][0],"\n",marks[i][1],"\n",marks[i][2],"\n",grades[i],"\n");
        }
    }
}
