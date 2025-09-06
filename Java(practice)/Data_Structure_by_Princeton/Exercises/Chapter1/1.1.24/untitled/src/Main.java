import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the first integer:");
        int p = scanner.nextInt();

        System.out.println("Enter the second integer:");
        int q = scanner.nextInt();

        System.out.println("Computing GCD of " + p + " and " + q);
        int gcd = euclid_gcd(p, q);
        System.out.println("H.C.F " + gcd);

        scanner.close();
    }

    static int euclid_gcd(int p, int q) {
        System.out.println("P is " + p + " and Q is " + q);
        if (q == 0) return p;
        if (p >= q) {
            return euclid_gcd(q, p % q);
        } else {
            return euclid_gcd(p, q % p);
        }
    }
}
