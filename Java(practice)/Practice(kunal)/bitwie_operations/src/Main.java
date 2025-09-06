public class Main {
    public static void main(String[] args) {
       // System.out.println(isOdd(5));
       int []arr={10,9,2,2,2,9,9,9,9,9,3,3,3,4,4,4};
        //System.out.println(unique(arr));
        //System.out.println(ith(8,4 ));
        //System.out.println(setting_ith_bit(8,5));
        //System.out.println(resetting_ith_bit(7,3));
        //System.out.println(last_poisition_1_bit(100));
        //int []check=new int [10];
        //int ans=population(arr,check);
        System.out.println(MagicNumber(5));

    }
    public static boolean isOdd(int n){
        return (n&1)==1;
    }
    public static int unique(int []arr) {
        int un=0;
        for(int i:arr){
            un^=i;
        }
        return un;
    }
    public static boolean ith(int number,int index){
        int check=1<<(index-1);
        return (number&check)!=0;
    }
    public static int setting_ith_bit(int number,int index)
    {int check=1<<(index-1);
        return (number|check);
    }
    public static int resetting_ith_bit(int number,int index)
    {int check=1<<(index-1);
        return (number^check);
    }
    public static int last_poisition_1_bit(int number){
        return (number&(-number));
    }

    public static String binary(int number) {
        String res = "";
        while (number != 0)
            if ((number & 1) == 1) {
                res = res + '1';
                number /= 2;
            } else {
                res = res + '0';
                number /= 2;
            }
    String ser="";
        for(int i=res.length()-1;i>=0;i--)
            ser=ser+res.charAt(i);
        return ser;
    }
    public static void filler(String ser,int []check){

        for (int i=ser.length()-1;i>=0;i--)
        {
            if(ser.charAt(i)=='1')
                check[i]++;

        }
    }
    public static int population(int []arr,int []check) {
        int res=0,j=0,c=0;
        for(int i:arr)
            filler(binary(i),check);
        int count=0;
        for(int i:check)
        {  if(i!=0)
                count++;
        else break;}
        int []check2= new int[count];
        c=count;
        for(int i:check)
        { if(i==0) break ;
            else { check2[j]=i;j++;}

        }
        j=0;
        for(int i=0;i<check2.length;i++)
            check2[i]%=3;
        for(int i=count-1;i>=0;i--)
        {res=res+check2[i]*(int)(Math.pow(2,j));j++;}
        return res;
    }
    public static int MagicNumber(int n){
        int base=5,ans=0;
        while(n!=0) {
           int last=n&1;
           n=n>>1;
           ans+=last*base;
           base*=5;
        }
        return ans;
    }
}