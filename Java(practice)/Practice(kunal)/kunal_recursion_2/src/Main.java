import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
       int []arr={5,6,7,8,9,1,2,3};
        //System.out.println(sorted(arr));
        //System.out.println(linear_search(arr,12));
        System.out.println(rotatedBinary(arr,0,5,5));
    }
    static boolean sorted(int []arr){
        int i=0;
        return helper(arr,i);
    }
    static boolean helper(int []arr,int start){
        if(start==arr.length-1) return true;
        if(arr[start]<=arr[start+1]) return helper(arr,start+1);
        else return false;
    }
    static int linear_search1(int []arr,int target){
        int index=0;
        return helper1(arr,target,index);
    }
    static int helper1(int []arr,int target,int index){
        if(index==arr.length) return -1;
        if(arr[index]==target) return index;
        else return helper1(arr,target,index+1);
    }
    static ArrayList<Integer> linear_search2(int []arr,int target,ArrayList<Integer> list){
        int index=0;
        return helper2(arr,target,index,list);
    }
    static ArrayList<Integer> helper2(int []arr,int target,int index,ArrayList<Integer> list){
        if(index==arr.length) return list;
        if(arr[index]==target) list.add(index);
        return helper2(arr,target,index+1,list);
    }
    static ArrayList<Integer> linear_search3(int []arr,int target){
        int index=0;
        return helper3(arr,target,index);
    }
    static ArrayList<Integer> helper3(int []arr,int target,int index){
        ArrayList<Integer> list=new ArrayList<>();
        if(index==arr.length) return list;
        if(arr[index]==target) list.add(index);
        ArrayList<Integer> collect=helper3(arr,target,index+1);
        list.addAll(collect);
        return list;
    }
    static int rotatedBinary(int []arr,int start,int end,int target){
        int mid=start+(end-start)/2;
        if(start>end) return -1;
        if(arr[mid]==target) return mid;
        if(arr[start]<=arr[mid]){
            if(target>=arr[start]&&target<=arr[mid])
                return rotatedBinary(arr,start,mid-1,target);
            else
                return rotatedBinary(arr,mid+1,end,target);
        } else {
            if (target >= arr[mid] && target <= arr[end])
                return rotatedBinary(arr, mid + 1, end, target);
            else
                return rotatedBinary(arr, start, mid - 1, target);
        }
    }
}