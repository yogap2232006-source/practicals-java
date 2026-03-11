package exercise8;
import java.util.Random;
import java.util.Scanner;

// Thread 1: Generates random numbers
class NumberGenerator extends Thread {

    int timeLimit; // time in seconds

    NumberGenerator(int time) {
        timeLimit = time;
    }

    public void run() {
        Random rand = new Random();

        try {
            for (int i = 1; i <= timeLimit; i++) {

                int num = rand.nextInt(100); // 0–99
                System.out.println("\nGenerated Number: " + num);

                if (num % 2 == 0) {
                    SquareThread sq = new SquareThread(num);
                    sq.start();
                } else {
                    CubeThread cb = new CubeThread(num);
                    cb.start();
                }

                Thread.sleep(1000); // wait for 1 second
            }
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("\nTime limit reached. Program stopped.");
    }
}

// Thread 2: Computes square of even number
class SquareThread extends Thread {
    int number;

    SquareThread(int n) {
        number = n;
    }

    public void run() {
        System.out.println("Square of " + number + " = " + (number * number));
    }
}

// Thread 3: Computes cube of odd number
class CubeThread extends Thread {
    int number;

    CubeThread(int n) {
        number = n;
    }

    public void run() {
        System.out.println("Cube of " + number + " = " + (number * number * number));
    }
}

// Main class
public class MultiThreadExample {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter time limit (in seconds): ");
        int seconds = sc.nextInt();

        NumberGenerator ng = new NumberGenerator(seconds);
        ng.start();

        sc.close();
    }
}
