import java.util.Scanner;

public class factorial
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long a,b;

        System.out.println("Enter n1 and n2 to find prime numbers between them");
        a= sc.nextLong();
        b= sc.nextLong();
        prime(a,b);
    }
    public static void prime(long start_range,long end_range)
    {
        for (long i=start_range;i<end_range;i++)
            if(checkPrime(i))
                System.out.print(i+" ");
    }
    public static boolean checkPrime(long number)
    {long a=2;
        while(a*a<=number) {
            if (number % a == 0)
                return false;
            a+=1;
        }
        return true;
    }

}
