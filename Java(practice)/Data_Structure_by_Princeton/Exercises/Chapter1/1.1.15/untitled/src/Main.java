public class Main {
    public static void main(String[] args) {
        //        1.1.15 Write a static method histogram() that takes an array a[] of int values and
//        an integer M as arguments and returns an array of length M whose ith entry is the number of times the integer i appeared in the argument array. If the values in a[] are all
//        between 0 and M–1, the sum of the values in the returned array should be equal to
//        a.length.
    int[] a = {1, 2, 3, 1, 2, 3, 0, 0, 2};
    int[] res = histogram(a, 4);
        for (int i = 0; i < res.length; i++) {
            System.out.println("Value " + i + " appears " + res[i] + " times.");
        }
        }
    static int[] histogram(int[]a,int m){
        int ans[]=new int[m];
        for (int i = 0; i < a.length; i++) {
            if(a[i]>=0&&a[i]<m)
                ans[a[i]]++;
        }
        return ans;
    }
}