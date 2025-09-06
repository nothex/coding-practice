
import java.util.Arrays;
import java.util.Scanner;


class Binary_Conversion{
    public static void main(String []args)
    { Scanner scanner =new Scanner(System.in);
        System.out.println("Enter a number to convert to binary");
        int a=scanner.nextInt();
        System.out.println("Enter a number to convert to binary");
        int b=scanner.nextInt();
        int A[]=new int[(int)(Math.log(a)/Math.log(2))+1];
        int B[]=new int[(int)(Math.log(b)/Math.log(2))+1];
        conversion(A, a);
        conversion(B, b);
        System.out.println(Arrays.toString(Add_Binary(A, B)));
        
    }
    public static void conversion(int[]A,int a)
    { int A_len=0;
        while(a!=0&&A_len<=A.length-1)
        {
            if(a%2==0) A[A_len]=0;
            else A[A_len]=1;
            a/=2;
            A_len++;
        }
    }
    public static int[] Add_Binary(int A[],int []B)
    {
        int c=0;
        for(int i=0;i<A.length;i++)
        {
            c=c+(int)Math.pow(2, i)*A[i];
        }
        for(int i=0;i<B.length;i++)
        {
            c=c+(int)Math.pow(2, i)*B[i];
        }
        int C[]=new int[(int)(Math.log(c)/Math.log(2))+1];
        conversion(C, c);
        return C;
        
    }

    }
        