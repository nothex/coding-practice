import java.io.OutputStream;

public class OrderAgnosticsBS {
    static int OrderAGbinary(int array[],int target)
    {
        int first=0,last=array.length-1,mid=0;
        boolean asc=false;
        if(array[first]<array[last])
            asc=true;
        else if (array[first]>array[last])
            asc=false;

        while (first <= last) {
               //mid=(first+last)/2;
               mid = first + (last - first) / 2;
               if (array[mid] == target)
                   return mid;
               if(asc) {
               if (array[mid] < target)
                       first = mid + 1;
                   else
                       last = mid - 1;
               }
               else
               {if (array[mid] < target)
                       last = mid - 1;
                   else
                       first = mid + 1;
               }
               }


        return -1;
    }
    public static void main(String[] args) {
        int a[]={8,5,4,3,2,1};
        //int a[]={1,2,3,4,5,8};
        int target=8;

        System.out.println("Target value is at :"+ OrderAGbinary(a,target));

    }
}
