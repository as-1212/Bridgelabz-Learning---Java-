import java.util.Scanner;
class CalculateGrade {
    public static void main(String[] args) {
		String grade = " ";
		String remarks = " ";
		//input the marks
        Scanner input = new Scanner(System.in);
        System.out.println("Enter marks for Physics: ");
        int physics = input.nextInt();
		System.out.println("Enter marks for Chemistry: ");
        int chemistry = input.nextInt();
        System.out.println("Enter marks for Maths: ");
        int maths = input.nextInt();
        //calculate total Marks and percentage
        double totalMarks = physics + chemistry + maths;
        double percentage = (totalMarks / 3);
		//checking the grrade and remarks
        if (percentage >= 80) {
            grade = "A";
            remarks = "(Level 4, above agency-normalized standards)";
        } 
		else if (percentage >= 70 && percentage < 80) {
            grade = "B";
            remarks = "(Level 3,at agency-normalized standards)";
        } 
		else if (percentage >= 60 && percentage < 70) {
            grade = "C";
            remarks = "(Level 2, below, but approaching agency-normalized standards)";
        } 
		else if (percentage >= 50 && percentage < 60) {
            grade = "D";
            remarks = "(Level 1, well below agency-normalized standards)";
        }
		else if (percentage >= 40 && percentage < 50) {
			grade = "E";
			remarks = "(Level 1-, too below agency-normalized standards)";
		}
		else if (percentage >= 0 && percentage < 40){
            grade = "R";
            remarks = "Remedial standards";
        }
		else {
			System.out.println("Enter valid numbers.");
		}
		//print the results
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);
    }
}
