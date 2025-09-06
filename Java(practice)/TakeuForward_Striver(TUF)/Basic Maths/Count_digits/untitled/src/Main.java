import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(" Give an integer N, return the number of digits in N");
        int N = scanner.nextInt();
        int count = 0;
        int dig = N;
        //brute force
//        while (N!=0)
//        {
//            N/=10;
//            count++;
//        }
//
//        System.out.println("The number "+dig+" has "+count+" digits");
//    }
        System.out.println("The number "+dig+" has "+(int)(Math.log10(N)+1)+" digits");
  }
}