package exercise9;
import java.util.Scanner;

// Class containing the shared method
class NumberPrinter {

    // Same method used by both threads
    void printNumbers(int start, int end) {
        for (int i = start; i <= end; i++) {
            System.out.println(Thread.currentThread().getName() + " : " + i);
            try {
                Thread.sleep(100); // delay to show asynchronous execution
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

// Thread class
class MyThread extends Thread {

    NumberPrinter printer;
    int start, end;

    MyThread(NumberPrinter p, int s, int e, String name) {
        printer = p;
        start = s;
        end = e;
        setName(name);
    }

    public void run() {
        printer.printNumbers(start, end);
    }
}

// Main class
public class ThreadSameMethodUserInput {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        NumberPrinter printer = new NumberPrinter();

        System.out.print("Enter start value for Thread 1: ");
        int s1 = sc.nextInt();
        System.out.print("Enter end value for Thread 1: ");
        int e1 = sc.nextInt();

        System.out.print("Enter start value for Thread 2: ");
        int s2 = sc.nextInt();
        System.out.print("Enter end value for Thread 2: ");
        int e2 = sc.nextInt();

        MyThread t1 = new MyThread(printer, s1, e1, "Thread1");
        MyThread t2 = new MyThread(printer, s2, e2, "Thread2");

        t1.start();
        t2.start();

        sc.close();
    }
}
