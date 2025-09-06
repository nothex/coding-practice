import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
       int []arr=new int[255];
        Arrays.fill(arr,-1);
        int l=0,r=0,len=0;
        String s="abcdabcad";
        while(r<s.length())
        {
            if(arr[s.charAt(r)]!=-1&&arr[s.charAt(r)]>=l)
                l=arr[s.charAt(r)]+1;
            len=Math.max(len,r-l+1);
            arr[s.charAt(r)]=r;
            r++;
        }
        System.out.println(len);
    }
}