public class NOFR
{
    public static int rotation(int arr[])
    {  int s=0,l=arr.length-1;
        while(s<l) {
            int m = s + (l - s) / 2;
            if (m > s && arr[m] > arr[m + 1])
                return m;
            if (m < l && arr[m] < arr[m - 1])
                return m - 1;
            if (arr[s] > arr[m])
                l = m - 1;
            else s = m + 1;
        }
        return -1;
    }

    public static void main(String[] args) {
     int num[]={1,3,4,9,11,13};
        System.out.println(rotation(num)+1);
    }
}
