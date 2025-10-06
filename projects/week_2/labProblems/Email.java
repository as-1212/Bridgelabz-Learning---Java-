import java.util.Scanner;
public class Email {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> emails = new ArrayList<>();
        System.out.println("Enter number of emails:");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter email " + (i + 1) + ": ");
            emails.add(sc.nextLine());
        }
        System.out.printf("\n%-25s %-15s %-15s %-10s %-10s %-10s\n",
                "Email", "Username", "Domain", "DomainName", "Extension", "Valid");
        for (String email : emails) {
            analyzeEmail(email);
        }
    }
    public static void analyzeEmail(String email) {
        boolean valid = isValidEmail(email);
        String username = "", domain = "", domainName = "", ext = "";
        if (valid) {
            int at = email.indexOf('@');
            int dot = email.lastIndexOf('.');
            username = email.substring(0, at);
            domain = email.substring(at + 1);
            domainName = email.substring(at + 1, dot);
            ext = email.substring(dot + 1);
        }
        System.out.printf("%-25s %-15s %-15s %-10s %-10s %-10s\n",
                email, username, domain, domainName, ext, valid ? "Yes" : "No");
    }
    public static boolean isValidEmail(String email) {
        int at = email.indexOf('@');
        int lastAt = email.lastIndexOf('@');
        int dot = email.lastIndexOf('.');
        return at > 0 && at == lastAt && dot > at && dot < email.length() - 1;
    }
}
