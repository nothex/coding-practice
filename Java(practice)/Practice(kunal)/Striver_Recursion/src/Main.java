class Recursion {

   static int fibo(int n){
       if(n<2) return n;
       return fibo(n-1)+fibo(n-2);
   }
    public static void main(String[] args){
       //int ans=fibo(4);
        //System.out.println(ans);
        //int []arr={2,3,4,5,9,11,15,20,25};
        //int bina=binary(arr,0, arr.length-1,-5 );
       // System.out.println(bina);
        //System.out.println(fiboFormula(25));
        int []arr={4,3,3,4,1,4,1,3,4,5,5,9,0,1,1,0,3};
        int un=0;
        for(int i:arr)
        {
            un=un^i;
        }
        System.out.println(un);
    }
    public static int binary(int []arr,int start,int end,int target) {
        if(start>end) return -1;
        int mid=start+(end-start)/2;
        if(arr[mid]==target) return mid;
        if(arr[mid]<target) return binary(arr,mid+1,end,target);
        else return binary(arr,start,mid-1,target);
   }
   public static int fiboFormula(int n){
      return (int)((Math.pow((1+Math.sqrt(5))/2,n)-Math.pow((1-Math.sqrt(5))/2,n))/Math.sqrt(5));
   }
}
