public class Seive {
    public static void main(String[] args) {
    int n=40;
    boolean[]primes=new boolean[n+1];
    sieve(40,primes);
    for(int i=2;i<=n;i++){
        if(!primes[i]) System.out.print(i+" ");
    }
    }
    //false in array means number is prime
    static void sieve(int n,boolean []prime){
        for(int i=2;i*i<=n;i++){
            if(!prime[i]){
              for(int j=i*2;j<=n;j+=i){
                  prime[j]=true;
              }
            }
        }
    }
}
