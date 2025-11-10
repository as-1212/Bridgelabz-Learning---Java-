import java.util.*;

public class CustomerServiceQueue {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. New Customer\n2. Serve Customer\n3. Display Queue\n4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter customer name: ");
                    queue.add(sc.nextLine());
                    break;
                case 2:
                    if (!queue.isEmpty())
                        System.out.println("Serving: " + queue.poll());
                    else
                        System.out.println("No customers waiting!");
                    break;
                case 3:
                    System.out.println("Queue: " + queue);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
            }
        }
    }
}
