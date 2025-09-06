import java.util.Arrays;

public class matrix_sort_search
{
    public static int []bs(int [][]mat,int target)
    {
        int start=0,end=mat.length-1;

        while(start<=mat.length&&end>=0)
        {   if(mat[start][end]==target) return new int[]{start,end};
            if(mat[start][end]>target)
            {
                end--;
            }
            else {
            start++;
            }
        }
        return new int[]{-1,-1};
    }

    public static void main(String[] args) {
        int [][]arr={{10,20,30,40},
                     {15,25,35,45},
                     {28,29,37,49},
                     {33,34,38,50}};
        System.out.println(Arrays.toString(bs(arr,38)));
    }
}
