import java.util.*;

public class TextEditorUndo {
    public static void main(String[] args) {
        Stack<String> actions = new Stack<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Type Text\n2. Undo\n3. View Content\n4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter text: ");
                    actions.push(sc.nextLine());
                    break;
                case 2:
                    if (!actions.isEmpty())
                        System.out.println("Undo: Removed '" + actions.pop() + "'");
                    else
                        System.out.println("Nothing to undo!");
                    break;
                case 3:
                    System.out.println("Current Content: " + actions);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
            }
        }
    }
}
