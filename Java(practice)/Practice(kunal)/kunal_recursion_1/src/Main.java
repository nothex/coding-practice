public class Main {
    static int sum1=0;
    public static void main(String[] args) {

        //print1(5);
        //print2(5);
        //print3(5);
        //int ans=factorial(5);
        //int ans1=sum(10);
        //int ans2=sum_of_digits(1342);
        //int ans3=product_of_digits(505);
        //int ans4=rev_number(45322,0,10);
        //rev_number2(342);
        System.out.println(count_zeros(30210));
    }
    static void print1(int n){
        if(n==0) return;
            System.out.print(n+" ");
            print1(n-1);
    }
    static void print2(int n){
        if(n==0) return;
        print2(n-1);
        System.out.print(n+" ");
    }
    static void print3(int n){
        if(n==0) return;
        System.out.print(n+" ");
        print3(n-1);
        System.out.print(n+" ");
    }
    static int factorial(int n){
        if(n==1) return 1;
        return n*factorial(n-1);
    }
    static int sum(int n){
        if(n==0) return 0;
        return n+sum(n-1);
    }
    static int sum_of_digits(int n){
        if(n==0) return 0;
        return n%10+sum_of_digits(n/10);
    }
    static int product_of_digits(int n){
        if(n==0) return 1;
        return ((n%10)*product_of_digits(n/10));
    }
    static int rev_number(int n,int sum,int base){
        if(n==1) return sum/10 ;
        sum=(sum+n%10)*base;
        return rev_number(n/10,sum,base);
    }
    static void rev_number2(int n){
        if(n==0) return ;
        int rem=n%10;
        sum1=sum1*10+rem;
        rev_number2(n/10);
    }
    static int rev_number3(int n){
       int digits=(int)(Math.log10(n))+1;
       return helper(n,digits);
    }
    public static int helper(int n,int digits){
      if(n%10==n) return n;
      int rem=n%10;
      return rem*(int)(Math.pow(10,digits-1))+helper(n/10,digits-1);
    }
    static boolean palind(int n){
        return (rev_number3(n)==n);
    }
    static int count_zeros(int n){
        int count=0;
        return helper2(n,count);
    }
    static int helper2(int n,int count){
        if(n==0) return count;
        if(n%10==0) count++;
        return helper2(n/10,count);
    }

}