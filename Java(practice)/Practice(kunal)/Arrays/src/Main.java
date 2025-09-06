import java.util.Arrays;
import java.util.Scanner;

class Main {


       /* public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
            int n = nums1.length;
            int m = nums2.length;
            int i = 0, j = 0, m1 = 0, m2 = 0;

            // Find median.
            for (int count = 0; count <= (n + m) / 2; count++) {
                m2 = m1;
                if (i != n && j != m) {
                    if (nums1[i] > nums2[j]) {
                        m1 = nums2[j++];
                    } else {
                        m1 = nums1[i++];
                    }
                } else if (i < n) {
                    m1 = nums1[i++];
                } else {
                    m1 = nums2[j++];
                }
            }

            // Check if the sum of n and m is odd.
            if ((n + m) % 2 == 1) {
                return (double) m1;
            } else {
                double ans = (double) m1 + (double) m2;
                return ans / 2.0;
            }
        }*/


    public static void main(String[] args) {
//        int a[][] = {
//                {1, 2, 3, 4},
//                {1, 2, 3},
//                {1, 2, 3, 4, 5, 6},
//                {1, 4, 3, 5}};
//        for (int[] array : a) {
//            System.out.println(Arrays.toString(array));
//        }

//        ArrayList<ArrayList<Integer>> list= new ArrayList<>();
//        ArrayList<Integer> list2= new ArrayList<>();
//        for(int i=0;i<2;i++)
//        {
//            list2.add(i);
//        }
//        list.add(list2);
//        for(ArrayList<Integer> element:list)
//        {
//            System.out.println(element);
//
//        }
        Scanner in = new Scanner (System.in);
        int a[]={1,3,23,9,18,5};
        System.out.println("Original Array : " +Arrays.toString(a));
       // swap(a,3,1);
        //System.out.println("Swapped Array : "+Arrays.toString(a));
        System.out.println("Max Value of Array is : "+max(a));
        System.out.println("Max Value of Array is : "+max(a,2));
        System.out.println("Reversed Array : "+Arrays.toString(reverse(a)));

    }
    public static void swap(int []input, int index_from, int index_to)
    {
        int temp;
        temp=input[index_from];
        input[index_from]=input[index_to];
        input[index_to]=temp;
    }
    public static int max(int []input)
    {
        int temp=input[0];
        for(int element:input)
        temp=Math.max(element,temp);
        return temp;
    }
    public static int max(int []input,int range)
    {
        int temp=input[0];
        for(int i=0;i<range;i++)
            temp=Math.max(input[i],temp);
        return temp;
    }
    public static int[] reverse(int []input) {
        int start = 0, end = input.length - 1;
        while (start <= end) {
            swap(input, start, end);
            start++;
            end--;

        }
        return input;
    }
}