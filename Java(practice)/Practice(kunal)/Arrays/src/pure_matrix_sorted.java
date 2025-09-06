import java.util.Arrays;

public class pure_matrix_sorted
{
    public static int []bs(int [][]mat,int target) {
        int rows = mat.length, cols = mat[0].length;

        if (rows == 1)
            return binarySearch(mat, 0, 0, cols - 1, target);
        int rStart = 0, rEnd = rows - 1, cMid = cols / 2;
        while (rStart < (rEnd - 1)) {
            int mid = rStart + (rEnd - rStart) / 2;
            if (mat[mid][cMid] == target)
                return new int[]{mid, cMid};
            if (mat[mid][cMid] < target)
                rStart = mid;
            else rEnd = mid;
        }
        if (mat[rStart][cMid] == target)
            return new int[]{rStart, cMid};
        if (mat[rStart + 1][cMid] == target)
            return new int[]{rStart + 1, cMid};

        if (target<=mat[rStart][cMid-1]){
         return binarySearch(mat,rStart,0,cMid-1,target);
        }
        if (target>=mat[rStart][cMid+1]&&target<=mat[rStart][cols-1]){
         return binarySearch(mat,rStart,cMid+1,cols-1,target);
        }
        if (target<=mat[rStart+1][cMid-1]){
         return binarySearch(mat,rStart+1,0,cMid-1,target);
        }
        else
            return binarySearch(mat,rStart+1,cMid+1,cols-1,target);
        }
        //search in the row provided

    static int[] binarySearch(int[][]matrix,int row,int cStart,int cEnd,int target)
    {
        while(cStart<=cEnd)
        {
            int mid=cStart+(cEnd-cStart)/2;
            if(matrix[row][mid]==target)
                return new int[]{row,mid};
            if(matrix[row][mid]<target) cStart=mid+1;
            else cEnd=mid-1;
        }
        return new int []{-1,-1};
    }

    public static void main(String[] args) {
        int [][]arr={{1,2,3,4},
                     {5,6,7,8},
                     {9,10,11,12},
                     {13,14,15,16}};
        System.out.println(Arrays.toString(bs(arr,9)));
    }
}
