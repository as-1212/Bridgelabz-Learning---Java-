class SamMarks {
	public static void main(String[] args) {
	// Define Maths,Physics and Chemistry Marks
	float mathsMarks = 94;
	float phyMarks = 95;
	float chemMarks = 100;
	
	// Calculate Average Marks
	float avg = ( mathsMarks + phyMarks + chemMarks )/300;
	float avgpercent = avg*100;
	
	// Display Average Percent Marks
	System.out.println("Sam's average mark in PCM is - " + avgpercent);
	}
}	
