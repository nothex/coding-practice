import edu.princeton.cs.algs4.StdOut;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //1.1.9 Write a code fragment that puts the binary representation of a positive integer N
//into a String s.
        Scanner scanner=new Scanner(System.in);
        String s="";
        System.out.println("Enter the integer value");
        int N=scanner.nextInt();
        for (int n=N ;n>0;n=n/2)
            s=(n%2)+s;
        StdOut.println(s);


    }
}