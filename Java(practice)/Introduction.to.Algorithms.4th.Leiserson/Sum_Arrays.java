
import java.util.Scanner;

public class Sum_Arrays
{
 public static void main(String[] args) {
    Scanner scanner=new Scanner(System.in);
    System.out.println("Enter size of Array");
    int n=scanner.nextInt();
    int A[]=new int[n];
    System.out.println("Enter integers");
    for (int i = 0; i < n; i++) {
        A[i]=scanner.nextInt();
    }
    int sum=0;
    for (int i = 0; i < A.length; i++) {
        sum+=A[i];
    }
    System.out.println("Sum of Elements is "+sum);
 }   
}
