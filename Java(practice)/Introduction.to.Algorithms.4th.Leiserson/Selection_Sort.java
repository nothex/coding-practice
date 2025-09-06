import java.util.Arrays;

public class Selection_Sort {
    public static void main(String[] args) {
        int []A={31,41,59,26,41,58};
        for(int i=0;i<A.length-1;i++){
            int small=A[i];
            int j=i+1;
            int index=0;
            while(j<A.length)
            {
                if(small>A[j])
                {small=A[j];
                 index=j;   
                }j++;
            }
            int temp=A[i];
                A[i]=small;
                A[index]=temp;
        }
        System.out.print(Arrays.toString(A));
    }
    
}
