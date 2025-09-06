import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = scanner.nextInt();
        int temp = n;
        int rev = 0;
        while (temp != 0) {
            int t = temp % 10;
            temp /= 10;
            rev = 10 * (rev) + t;
        }
        if(rev==n)
        System.out.println(rev+" is palindrome");
        else System.out.println("It is not palindrome");
    }
}