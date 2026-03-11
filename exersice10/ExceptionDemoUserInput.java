package exersice10;
import java.util.Scanner;

public class ExceptionDemoUserInput {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        /* ===============================
           a) Arithmetic Exception
           =============================== */
        try {
            System.out.println("\n--- Arithmetic Exception ---");
            System.out.print("Enter dividend: ");
            int a = sc.nextInt();
            System.out.print("Enter divisor: ");
            int b = sc.nextInt();
            int c = a / b; // may cause division by zero
            System.out.println("Result: " + c);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception caught: " + e);
        }

        sc.nextLine(); // clear buffer

        /* ===============================
           b) Number Format Exception
           =============================== */
        try {
            System.out.println("\n--- Number Format Exception ---");
            System.out.print("Enter a number as string: ");
            String str = sc.nextLine(); // user input string
            int num = Integer.parseInt(str); // may cause exception
            System.out.println("Converted number: " + num);
        } catch (NumberFormatException e) {
            System.out.println("Number Format Exception caught: " + e);
        }

        /* ===============================
           c) Array Index Out of Bound Exception
           =============================== */
        try {
            System.out.println("\n--- Array Index Out of Bound Exception ---");
            System.out.print("Enter array size: ");
            int size = sc.nextInt();
            int[] arr = new int[size];

            System.out.print("Enter index to access: ");
            int index = sc.nextInt(); // may be invalid
            arr[index] = 100;
            System.out.println("Value at index " + index + ": " + arr[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out of Bound Exception caught: " + e);
        }

        /* ===============================
           d) Negative Array Size Exception
           =============================== */
        try {
            System.out.println("\n--- Negative Array Size Exception ---");
            System.out.print("Enter array size: ");
            int nsize = sc.nextInt(); // may be negative
            int[] arr2 = new int[nsize];
            System.out.println("Array created successfully with size " + nsize);
        } catch (NegativeArraySizeException e) {
            System.out.println("Negative Array Size Exception caught: " + e);
        }

        sc.close();
    }
}
