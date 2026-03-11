package exercise7;
import java.util.Scanner;

public class StringBufferOperations {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        StringBuffer sb = new StringBuffer(sc.nextLine());

        int choice;

        do {
            System.out.println("\n--- STRINGBUFFER OPERATIONS ---");
            System.out.println("1. Find Length of String");
            System.out.println("2. Reverse the String");
            System.out.println("3. Delete a Substring");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    // a) Length of string
                    System.out.println("Length of the string: " + sb.length());
                    break;

                case 2:
                    // b) Reverse string
                    StringBuffer reversed = new StringBuffer(sb);
                    reversed.reverse();
                    System.out.println("Reversed String: " + reversed);
                    break;

                case 3:
                    // c) Delete substring
                    System.out.print("Enter starting index: ");
                    int start = sc.nextInt();

                    System.out.print("Enter ending index: ");
                    int end = sc.nextInt();

                    if (start >= 0 && end <= sb.length() && start < end) {
                        StringBuffer modified = new StringBuffer(sb);
                        modified.delete(start, end);
                        System.out.println("String after deletion: " + modified);
                    } else {
                        System.out.println("Invalid index range!");
                    }
                    break;

                case 4:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}
