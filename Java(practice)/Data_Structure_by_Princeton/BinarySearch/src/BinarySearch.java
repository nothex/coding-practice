import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdIn;
import edu.princeton.cs.algs4.StdOut;

import java.util.Arrays;
public class BinarySearch
{
    public static int rank(int key,int []a)
    {
        int lo=0,hi=a.length-1;
        while(lo<=hi)
        {
            int mid=lo+(hi-lo)/2;
            if(a[mid]==key) return mid;
            if(key>a[mid]) lo=mid+1;
            else hi=mid-1;
        } return -1;
    }

    public static void main(String[] args) {
        int []whitelist= In.readInts(args[0]);
        Arrays.sort(whitelist);
        while(!StdIn.isEmpty())
        {
            int key=StdIn.readInt();
            if(rank(key,whitelist)==-1)
                StdOut.print(key+ " is not present\n");
            else StdOut.print(key+ " is present\n");
        }
    }
}
