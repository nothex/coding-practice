public class power_multiply {
    public static void main(String[] args) {

            //range xor for a,b =xor(b)^xor(a-1)
            int a=3;
            int b=9;
            int ans=print_XOR(b)^print_XOR(a-1);
            System.out.println(ans);
            int ans2=0;
          for (int i=a;i<=b;i++){
              ans2^=i;
          }
        System.out.println(ans2);
        }



    public static int SetBits(int n){
        int count=0;
        while(n>0){
            count++;
            n-=n&-n;
        }
        /*while(n>0){
            count++;
            n-=(n&(n-1));
        }*/
        return count;
    }
    public static int pow_base(int pow,int base ){
        int ans=1;
        while(pow>0){
            if((pow&1)==1)
                ans*=base;
            base*=base;
            pow=pow>>1;
        }
        return ans;
    }
    public static int print_XOR(int a){
        if(a%4==0) return a;
        if(a%4==1) return 1;
        if(a%4==2) return a+1;
        return 0;

    }
}
