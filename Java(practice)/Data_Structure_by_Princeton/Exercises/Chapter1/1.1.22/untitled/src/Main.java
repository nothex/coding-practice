
public class Main {
    public static void main(String[] args) {
    int []A={1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50};
    Binary_Search(0,0,A.length-1,A,0);
    }
    static int Binary_Search(int target,int l,int h,int []A,int depth){
        int mid=(h-l)/2+l;
        for (int i = 0; i < depth; i++) {
            System.out.print("  "); // Print indentation
        }
        System.out.println("Depth " + depth + ": low = " + l + ", high = " + h);
        if(l>h) return -1;
        if(A[mid]==target) return mid;
        if(A[mid]<target) {
            return Binary_Search(target,mid+1,h,A,depth+1);
        }
        else {
            return Binary_Search(target,l,mid-1,A,depth+1);
        }
    }
}