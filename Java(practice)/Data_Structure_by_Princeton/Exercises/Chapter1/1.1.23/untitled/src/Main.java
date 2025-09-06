import java.util.Arrays;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Check if a valid second argument (+ or -) is passed
        if (args.length != 1 || !(args[0].equals("+") || args[0].equals("-"))) {
            System.out.println("Please provide + or - as a second argument.");
            return;
        }

        // Generate whitelist
        System.out.println("Enter the number of whitelist entries:");
        int ent = scanner.nextInt();
        System.out.println("Enter the range for the whitelist:");
        int rang = scanner.nextInt();
        int[] white = whitelist(ent, rang);
        Arrays.sort(white);
        System.out.println("Generated whitelist: ");
        System.out.println(Arrays.toString(white));

        // Accept numbers to check against the whitelist
        System.out.println("Enter numbers to check (separated by spaces), end with a non-number:");
        while (scanner.hasNextInt()) {
            int key = scanner.nextInt();
            int result = binarySearch(white, key);

            // Handle + or - based on the second argument
            if (args[0].equals("+")) {
                if (result == -1) {
                    System.out.println(key + " is NOT in the whitelist.");
                }
            } else if (args[0].equals("-")) {
                if (result != -1) {
                    System.out.println(key + " is in the whitelist.");
                }
            }
        }
    }

    // Binary Search Method
    static int binarySearch(int[] arr, int key) {
        int lo = 0, hi = arr.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (arr[mid] == key) {
                return mid;
            } else if (arr[mid] > key) {
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }
        return -1;
    }

    // Method to generate random whitelist
    static int[] whitelist(int entries, int range) {
        int[] data = new int[entries];
        for (int i = 0; i < entries; i++) {
            data[i] = (int) (Math.random() * (range + 1));
        }
        return data;
    }
}
