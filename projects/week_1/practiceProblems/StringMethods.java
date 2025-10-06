import java.util.Scanner;
public class StringMethods {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your full name (first and last): ");
        String fullName = sc.nextLine();
        System.out.print("Enter your favorite programming language: ");
        String favLanguage = sc.nextLine();
        System.out.print("Write a sentence about your programming experience: ");
        String experience = sc.nextLine();
        String[] nameParts = fullName.trim().split("\\s+");
        String firstName = nameParts.length > 0 ? nameParts[0] : "";
        String lastName = nameParts.length > 1 ? nameParts[nameParts.length - 1] : "";
        int charCount = experience.replace(" ", "").length();
        String favLangUpper = favLanguage.toUpperCase();
        System.out.println("\n----- Summary -----");
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Favorite Language (Uppercase): " + favLangUpper);
        System.out.println("Characters in your sentence (no spaces): " + charCount);
        System.out.println("Your Experience: " + experience);
        scanner.close();
    }
}
