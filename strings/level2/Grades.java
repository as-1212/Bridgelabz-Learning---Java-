import java.util.Scanner;
import java.util.Random;
class Grades {
    public static int[][] generateMarks(int students) {
        Random rand = new Random();
        int[][] marks = new int[students][3];
        for (int i = 0; i < students; i++) {
            for (int j = 0; j < 3; j++) {
                marks[i][j] = rand.nextInt(51) + 50;
            }
        }
        return marks;
    }
    public static double[][] calculateScores(int[][] marks) {
        double[][] result = new double[marks.length][3];
        for (int i = 0; i < marks.length; i++) {
            int total = marks[i][0] + marks[i][1] + marks[i][2];
            double average = total / 3.0;
            double percentage = (total / 300.0) * 100;
            result[i][0] = total;
            result[i][1] = Math.round(average * 100.0) / 100.0;
            result[i][2] = Math.round(percentage * 100.0) / 100.0;
        }
        return result;
    }
    public static String[] calculateGrades(double[][] scores) {
        String[] grades = new String[scores.length];
        for (int i = 0; i < scores.length; i++) {
            double pct = scores[i][2];
            if (pct >= 80 ) {
				grades[i] = "A";
			}
            else if (pct >= 70 && pct <= 79) {
				grades[i] = "B";
			}
            else if (pct >= 60 && pct <= 69) {
				grades[i] = "C";
			}
            else if (pct >= 50 && pct <= 59) {
				grades[i] = "D";
			}
            else if (pct >= 40 && pct <= 49) {
				grades[i] = "E";
			}
            else {
				grades[i] = "F";
			}
        }
        return grades;
    }
    public static void display(int[][] marks, double[][] scores, String[] grades) {
        System.out.println("Phy\tChem\tMath\tTotal\tAvg\t% \tGrade");
        for (int i = 0; i < marks.length; i++) {
            System.out.print(marks[i][0] + "\t" + marks[i][1] + "\t" + marks[i][2] + "\t");
            System.out.print((int) scores[i][0] + "\t" + scores[i][1] + "\t" + scores[i][2] + "\t" + grades[i]);
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int[][] marks = generateMarks(10);
        double[][] scores = calculateScores(marks);
        String[] grades = calculateGrades(scores);
        display(marks, scores, grades);
    }
}
