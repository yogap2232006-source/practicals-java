package exercise4;
import java.util.Random;
import java.util.Scanner;

public class RandomRangeMessage {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Enter lower limit: ");
        int lower = sc.nextInt();

        System.out.print("Enter upper limit: ");
        int upper = sc.nextInt();

        // Generate random number between limits
        int num = rand.nextInt(upper - lower + 1) + lower;

        System.out.println("\nRandom Number Generated: " + num);

        // Print message based on the range
        if (num <= lower + (upper - lower) / 3) {
            System.out.println("Message: Value is in the LOWER range.");
        } 
        else if (num <= lower + 2 * (upper - lower) / 3) {
            System.out.println("Message: Value is in the MIDDLE range.");
        } 
        else {
            System.out.println("Message: Value is in the UPPER range.");
        }

        sc.close();
    }
}
