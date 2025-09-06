public class Main {
    public static void main(String[] args) {
        print_Print_primes(40);
    }
    public static void print_Print_primes(int n){
        for(int i=1;i<=n;i+=2){
            if(isPrime(i)) System.out.println(i);

        }
    }
    public static boolean isPrime(int n){
        int i=2;
        while(i*i<=n)
        {if(n%i==0) return false;
            i++;}
        return true;
    }
}