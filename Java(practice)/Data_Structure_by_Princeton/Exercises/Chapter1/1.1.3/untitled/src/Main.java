import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //1.1.3 Write a program that takes three integer command-line arguments and prints
        //equal if all three are equal, and not equal otherwise.
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter three integers");
         int a=scanner.nextInt();
        int b=scanner.nextInt();
        int c=scanner.nextInt();
        if(a==b&&b==c) System.out.println("Equal");
        else System.out.println("Not Equal");
//

    }
}