package exersice11;
import java.io.File;
import java.util.Scanner;

public class FileInfoDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter file path or name: ");
        String fileName = sc.nextLine();

        File file = new File(fileName);

        System.out.println("\n--- File Information ---");

        // Check if file exists
        if (file.exists()) {
            System.out.println("File exists: YES");
        } else {
            System.out.println("File exists: NO");
        }

        // Check if file is readable
        System.out.println("File readable: " + file.canRead());

        // Check if file is writable
        System.out.println("File writable: " + file.canWrite());

        // Check type of file
        if (file.isFile()) {
            System.out.println("Type: Regular File");
        } else if (file.isDirectory()) {
            System.out.println("Type: Directory");
        } else {
            System.out.println("Type: Unknown");
        }

        // Length of the file in bytes
        System.out.println("Length (in bytes): " + file.length());

        sc.close();
    }
}
