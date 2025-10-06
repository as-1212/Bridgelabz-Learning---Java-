import java.util.Scanner;
class Voting {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] ages = new int[10];
        // Input ages of students
        for (int i = 0; i < ages.length; i++) {
            System.out.println("Enter age of student " + (i + 1) + ": ");
            ages[i] = input.nextInt();
        }
        // Checking voting eligibility and displaying results
        for (int i = 0; i < ages.length; i++) {
            if (ages[i] < 0) {
                 System.out.println("Invalid age entered for student " + (i + 1));
            } 
			else if (ages[i] >= 18) {
                System.out.println("The student with age " + ages[i] + " can vote.");
            } 
			else {
                System.out.println("The student with age " + ages[i] + " cannot vote.");
            }
        }
    }
}
