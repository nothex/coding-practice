public class Main {
    public static void main(String[] args) {
        //1.1.14 Write a static method lg() that takes an int value N as argument and returns
        //the largest int not larger than the base-2 logarithm of N. Do not use Math.
        System.out.println(lg(31));
        }
        static int lg(int n){
        int log=0;
        while(n>0)
        {
            n/=2;
            log++;
        }
        return log-1;
    }
    }
