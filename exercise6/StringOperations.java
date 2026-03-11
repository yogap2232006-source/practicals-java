package exercise6;
import java.util.Scanner;

public class StringOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input two strings
        System.out.print("Enter String 1: ");
        String s1 = sc.nextLine();

        System.out.print("Enter String 2: ");
        String s2 = sc.nextLine();

        int choice;
        
        do {
            System.out.println("\n--- STRING OPERATIONS MENU ---");
            System.out.println("1. Concatenate Strings");
            System.out.println("2. Search a Substring");
            System.out.println("3. Extract Substring (Choose String 1 or 2)");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();  // clear buffer

            switch (choice) {
                case 1:
                    System.out.println("\nConcatenated String: " + s1.concat(s2));
                    break;

                case 2:
                    System.out.print("Enter substring to search: ");
                    String sub = sc.nextLine();
                    
                    if (s1.contains(sub)) 
                        System.out.println("\"" + sub + "\" found in String 1");
                    else if (s2.contains(sub))
                        System.out.println("\"" + sub + "\" found in String 2");
                    else
                        System.out.println("Substring NOT found in both strings.");
                    break;

                case 3:
                    System.out.println("\nExtract substring from:");
                    System.out.println("1. String 1");
                    System.out.println("2. String 2");
                    System.out.print("Enter option: ");
                    int opt = sc.nextInt();
                    sc.nextLine();

                    String selected = (opt == 1) ? s1 : s2;

                    System.out.println("Selected String: " + selected);
                    System.out.print("Enter start index: ");
                    int start = sc.nextInt();
                    System.out.print("Enter end index: ");
                    int end = sc.nextInt();

                    if (start >= 0 && end <= selected.length() && start < end) {
                        System.out.println("Extracted Substring: " + selected.substring(start, end));
                    } else {
                        System.out.println("Invalid indices!");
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
