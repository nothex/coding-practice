import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


//1.1.13 Write a code fragment to print the transposition (rows and columns changed)
//of a two-dimensional array with M rows and N columns.
        System.out.println("Enter row");
        Scanner scanner = new Scanner(System.in);
        int r = scanner.nextInt();
        System.out.println("Enter column");
        int c = scanner.nextInt();
        int[][] arr = new int[r][c];
        int digits = 1;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                arr[i][j] = digits++;
            }
        }
        for (int[] ar : arr) {
            System.out.println(Arrays.toString(ar));
        }

        for (int i = 0; i < c; i++) {
            for (int j = i + 1; j < r; j++) {

                int temp = arr[j][i];
                arr[j][i] = arr[i][j];
                arr[i][j] = temp;
            }
        }

        System.out.println("After tranpose\n");
        for (int[] ar : arr) {
            System.out.println(Arrays.toString(ar));
        }
    }
}