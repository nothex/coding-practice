import java.util.Arrays;

class Insertion_Sort_rev{
    public static void main(String []args)
    {
        int []A={31,41,59,26,41,58};
        for(int i=1;i<A.length;i++)
        {
            int key=A[i];
            int j=i-1;
            while(j>=0&&A[j]<key)
            {
                A[j+1]=A[j];
                j--;
            }
            A[j+1]=key;
        }
        System.out.println(Arrays.toString(A));
}
}