import javax.sound.midi.Soundbank;
import java.util.Scanner;

public class Questions
{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
       // System.out.println("Enter prime to check whether prime or not");
        System.out.println("Print all three digit Armstrong numbers");
      //  int n = scanner.nextInt();
        for(int i=100;i<=1000;i++) {
            if (checkArm(i))
                System.out.println(i+" is an Armstrong Number");
        }
       /* if(isPrime(n))
        {
            System.out.println("This is prime number");

        }
        else System.out.println("This is not prime number");
    }
    static boolean isPrime(int num)
    {int c=2;
        while(c*c<=num)
        {
          if(num%c==0)
              return false;
          else c++;
        }
        return true;
    }*/


    }
    static boolean checkArm(int armstrong) {
        int temp = armstrong, remainder, check = 0;
        while (temp != 0) {
            remainder = temp % 10;
            check = check + remainder*remainder*remainder;
            temp = temp / 10;
        }
        return check == armstrong;
    }
}

