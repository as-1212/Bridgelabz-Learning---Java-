import java.util.Scanner;
class StudentVoteChecker {
    public static boolean canStudentVote(int age) {
        if (age < 0) {
			return false;
		}
        return age >= 18;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] ages = new int[10];
        for (int i = 0; i < 10; i++) {
            System.out.println("Enter age of student " + (i + 1) + ": ");
            ages[i] = input.nextInt();
            if (canStudentVote(ages[i])) {
                System.out.println("Eligible to vote.");
            } 
			else {
                System.out.println("Not eligible to vote.");
            }
        }
    }
}
