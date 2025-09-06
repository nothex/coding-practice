import java.util.Scanner;

public class Fibo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter limit for fibonacci series");
        int n=scanner.nextInt();
       int a=0,b=1,i=2,c=0;
       while(i<=n)
       {   i++;
           c=a+b;
           a=b;
           b=c;
       }
        System.out.println(c);
    }
}
