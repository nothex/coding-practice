public class Main {
    public static void main(String[] args)
    {
    int []a={2,4,5,6,7,8,11,232,333};
        System.out.println(rank(4,a));
    }
    public static int rank(int key,int[]a)
    {
        return rank(key,a,0,a.length-1);
    }
    public static int rank(int key,int []a,int lo,int hi)
    {
        if(lo>hi) return -1;
        int mid=lo+(hi-lo)/2;
        if(a[mid]==key) return mid;
        if(key<a[mid]) return rank(key,a,lo,mid-1);
        else return rank(key,a,mid+1,hi);
    }
}
