package exercise2;
import java.util.Scanner;

public class MatrixMultiplication {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows of Matrix 1: ");
        int r1 = sc.nextInt();
        System.out.print("Enter columns of Matrix 1: ");
        int c1 = sc.nextInt();

        System.out.print("Enter rows of Matrix 2: ");
        int r2 = sc.nextInt();
        System.out.print("Enter columns of Matrix 2: ");
        int c2 = sc.nextInt();

        if (c1 != r2) {
            System.out.println("Matrix multiplication NOT possible!");
            return;
        }

        int a[][] = new int[r1][c1];
        int b[][] = new int[r2][c2];
        int mul[][] = new int[r1][c2];

        System.out.println("\nEnter Matrix 1:");
        for (int i = 0; i < r1; i++)
            for (int j = 0; j < c1; j++)
                a[i][j] = sc.nextInt();

        System.out.println("\nEnter Matrix 2:");
        for (int i = 0; i < r2; i++)
            for (int j = 0; j < c2; j++)
                b[i][j] = sc.nextInt();

        // Correct multiplication logic
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                mul[i][j] = 0;
                for (int k = 0; k < c1; k++) {
                    mul[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        System.out.println("\nResultant Matrix:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++)
                System.out.print(mul[i][j] + " ");
            System.out.println();
        }

        sc.close();
    }
}
