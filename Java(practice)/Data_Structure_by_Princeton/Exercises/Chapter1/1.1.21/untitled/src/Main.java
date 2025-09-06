import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        /*1.1.21 Write a program that reads in lines from standard input with each line containing a name and two integers and then uses printf() to print a table with a column of
the names, the integers, and the result of dividing the first by the second, accurate to
three decimal places. You could use a program like this to tabulate batting averages for
baseball players or grades for students.*/
        Scanner scanner = new Scanner(System.in);

        // Print table header
        System.out.printf("%-15s %-10s %-10s %-15s%n", "Name", "Int1", "Int2", "Result (Int1/Int2)");

        // Read lines from standard input until there is no more input
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.split("\\s+");

            // Ensure we have exactly three parts
            if (parts.length < 3) {
                System.err.println("Invalid input format. Each line must contain a name followed by two integers.");
                continue;
            }

            String name = parts[0];
            int int1, int2;

            try {
                int1 = Integer.parseInt(parts[1]);
                int2 = Integer.parseInt(parts[2]);
            } catch (NumberFormatException e) {
                System.err.println("Invalid integer format.");
                continue;
            }

            // Compute the result of dividing int1 by int2
            double result;
            if (int2 == 0) {
                result = Double.NaN; // Handle division by zero
            } else {
                result = (double) int1 / int2;
            }

            // Print the result in a formatted table
            System.out.printf("%-15s %-10d %-10d %-15.3f%n", name, int1, int2, result);
        }

        scanner.close();
    }
}
