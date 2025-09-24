import java.util.Scanner;

public class AntiDiagonalArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input size
        System.out.print("Enter size of square matrix (n): ");
        int n = sc.nextInt();

        int[][] matrix = new int[n][n];

        // Input matrix
        System.out.println("Enter elements of the matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        // Array to store anti-diagonal
        int[] antiDiagonal = new int[n];

        // Extract anti-diagonal elements
        for (int i = 0; i < n; i++) {
            antiDiagonal[i] = matrix[i][n - 1 - i];
        }

        // Print matrix
        System.out.println("\nMatrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // Print anti-diagonal array
        System.out.println("\nAnti-Diagonal Array:");
        for (int i = 0; i < n; i++) {
            System.out.print(antiDiagonal[i] + " ");
        }

        sc.close();
    }
}
