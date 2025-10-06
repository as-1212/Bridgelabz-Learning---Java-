import java.util.Scanner;
class YoungestTallest{
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
		// Input the age and height of the three friends
         System.out.println("Enter age of Amar:");
        int amarAge = input.nextInt();
		System.out.println("Enter age of Akbar:");
        int akbarAge = input.nextInt();
		System.out.println("Enter age of Anthony:");
        int anthonyAge = input.nextInt();
		System.out.println("Enter height of Amar:");
        int amarHeight = input.nextInt();
		System.out.println("Enter height of Akbar:");
        int akbarHeight = input.nextInt();
		System.out.println("Enter height of Anthony:");
        int anthonyHeight = input.nextInt();
		//checking who is youngest
		if ( amarAge < akbarAge && amarAge < anthonyAge ){
			System.out.println("Amar is youngest among friends ");
		} 
		else if ( akbarAge < amarAge && akbarAge < anthonyAge ){
			System.out.println("Akbar is youngest among friends ");
		} 
		else { 
			System.out.println("Anthony is youngest among friends");
		} 
		//checking who is tallest 
		if (amarHeight > akbarHeight && amarHeight > anthonyHeight) {
			System.out.println("Amar is tallest among friends ");
		} 
		else if (akbarHeight > amarHeight && akbarHeight > anthonyHeight) {
			System.out.println("Akbar is tallest among friends ");
		} 
		else { 
			System.out.println("Anthony is tallest among friends");
		}
	}
}