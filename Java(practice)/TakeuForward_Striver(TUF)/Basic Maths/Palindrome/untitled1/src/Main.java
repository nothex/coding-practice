public class Main {
    public static void main(String[] args) {
        System.out.println("GCD of "+9999 +" and "+45 +" is "+slightbetter(9999,45));
        System.out.println("GCD of "+117 +" and "+13 +" is "+bruteforce(117,13));
        System.out.println("GCD of "+11223 +" and "+3 +" is "+euclidean_gcd(11223,3));
    }
    public static int bruteforce(int n1,int n2)
    { int gcd=1;
        for(int i=2;i<=Math.min(n1,n2);i++){
            if(n1%i==0&&n2%i==0)
                gcd=i;
        }
        return gcd;
    }
    public static int slightbetter(int n1,int n2)
    { int gcd=-1;
        for(int i=Math.min(n1,n2);i>=2;i--){
            if(n1%i==0&&n2%i==0) {
                gcd = i;
                return gcd;
            }
        }
        return 1;
    }
    public static int euclidean_gcd(int a,int b){
        while(a>0&&b>0){
            if(a>b)
                a=a%b;
            else b=b%a;
        }
        if(a==0)
            return b;
        return a;
    }
}
