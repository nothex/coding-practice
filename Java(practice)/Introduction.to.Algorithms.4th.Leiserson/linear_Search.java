
import java.util.Scanner;

class linear_Search {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] A = {31, 41, 59, 26, 41, 58};
        System.out.println("Enter the element to search");
        int target = scanner.nextInt();
        for (int i = 0; i < A.length; i++) {
            if (A[i] == target) {
                System.out.println("Element " + A[i] + " found at index " + i);
                break;
            } else if (i + 1 == A.length) {
                System.out.println("Element not found");
            }
        }
        scanner.close();

    }
}
