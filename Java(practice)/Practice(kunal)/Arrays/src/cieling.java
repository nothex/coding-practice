import java.util.Arrays;

public class cieling
{
    public static void main(String[] args) {
        int []arr={-18,-12,-4,0,2,3,4,15,16,18,22,45,89};
        System.out.println(arr[ciel(arr,17)]);
    }
    public static int ciel(int[] arr, int target)
    { int start=0,end=arr.length-1,mid=0;
        while(start<=end)
        {
            mid=start+(end-start)/2;
            if(arr[mid]==target) return mid;
            if(arr[mid]>target){ end=mid-1; }
            if(arr[mid]<target){ start=mid+1; }
        }
       return start;
    }
}
