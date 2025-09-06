import java.util.Scanner;

public class digit_Rep {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number ");
       /* long a = scanner.nextLong();
        System.out.println("Enter digit to find frequency in the given number");
        int b = scanner.nextInt();
        int counter = 0;
        long c = a;
        while (c != 0) {
            if (c % 10 == b) {
                counter++;
                c = c / 10;
            } else
                c = c / 10;
        }
        System.out.println(counter);
    }*/

        int a = scanner.nextInt();
        int b = a, rev = 0;
        while (b != 0) {
            rev = rev*10+b % 10;
            b = b / 10;
        }
        System.out.println(rev);
    }

}
