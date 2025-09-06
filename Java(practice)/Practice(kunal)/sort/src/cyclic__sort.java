import java.util.Arrays;

public class cyclic__sort
{
    public static void main(String[] args) {
        int arr1[] = {5, 3, 2, 4, 1};
        int arr2[] = {0, 2, 1, 4, 5};
       // cyclic_sort(arr1);
       // System.out.println(Arrays.toString(arr1));
        System.out.println(missing_number(arr2));
    }
        public static void cyclic_sort(int []arr)
        {int check=0;
            while (check < arr.length) {
                if (check + 1 == arr[check])
                    check++;
                 else
                    swap(arr, arr[check] - 1, check);
            }
        }
    public static int missing_number(int []arr)
    {int check=0;
        while (check < arr.length) {
            if (check  == arr[check])
                check++;
            else if (arr[check] == arr.length) {
                check++;
                continue;
            } else
                swap(arr, arr[check], check);
        }
        int res=-1;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]!=i)
            {
                res=i;
                break;
            }
        }if(res==-1)
            return arr.length;
        else return res;
    }
    public static void swap(int arr[],int a,int b)
    {
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
    }
}