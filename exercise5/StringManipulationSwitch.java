package exercise5;
import java.util.Scanner;

public class StringManipulationSwitch {

    // Function to find length of char array
    public static int findLength(char[] arr) {
        int count = 0;
        for (char c : arr) {
            count++;
        }
        return count;
    }

    // Function to find character at position
    public static char findCharAt(char[] arr, int pos) {
        return arr[pos];
    }

    // Function to concatenate two char arrays
    public static char[] concatenate(char[] a, char[] b) {
        int len1 = findLength(a);
        int len2 = findLength(b);

        char[] result = new char[len1 + len2];

        // Copy first array
        for (int i = 0; i < len1; i++) {
            result[i] = a[i];
        }

        // Copy second array
        for (int i = 0; i < len2; i++) {
            result[len1 + i] = b[i];
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s1 = sc.nextLine();
        char[] arr1 = s1.toCharArray();

        System.out.print("Enter second string: ");
        String s2 = sc.nextLine();
        char[] arr2 = s2.toCharArray();

        int choice;

        do {
            System.out.println("\n--- STRING OPERATIONS ---");
            System.out.println("1. Find Length");
            System.out.println("2. Find Character at Position");
            System.out.println("3. Concatenate Strings");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nLength of first string: " + findLength(arr1));
                    System.out.println("Length of second string: " + findLength(arr2));
                    break;

                case 2:
                    System.out.print("\nEnter position (0-based index) for first string: ");
                    int pos = sc.nextInt();
                    if (pos >= 0 && pos < arr1.length) {
                        System.out.println("Character at position " + pos + ": " + findCharAt(arr1, pos));
                    } else {
                        System.out.println("Invalid position!");
                    }
                    break;

                case 3:
                    char[] concat = concatenate(arr1, arr2);
                    System.out.print("\nConcatenated String: ");
                    System.out.println(concat);
                    break;

                case 4:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}
