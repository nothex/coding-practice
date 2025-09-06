import java.util.Scanner;

public class hcf_lcm {
    public static void main(String[] args) {
        System.out.println("Enter a number to find the fibonacci term");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
//        int b= sc.nextInt();
//        int divider=0,dividend=0,ans=1;
//        if(a>b) {
//            divider = b;
//            dividend = a;
//        }
//        else {divider=a;
//            dividend=b;}
//        while(divider!=0)
//        {if(dividend%divider==0) {
//            ans = divider;
//            break;
//        } else divider=dividend%divider;
//        }
//        System.out.println("H.C.F is "+ans);
//        System.out.println("L.C.M is "+(a*b)/ans);
        int  a = 0, b = 1,c=0;
        if (num == 1)
            c = 0;
        else if (num == 2)
            c = 1;
        else {
            for (int i = 2; i <= num; i++) {
                c=a+b;
                a=b;
                b=c;
            }
        }
        System.out.println(c);
    }
}
