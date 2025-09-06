import java.util.Arrays;

public class binary_in_matrix {
    public static int[] binary(int[][] mat, int target) {
        int start = 0, end = mat.length * mat[0].length - 1, col = mat[0].length;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (mat[mid / col][mid % col] == target)
                return new int[]{mid / col, mid % col};
            if (mat[mid / col][mid % col] < target)
                start = mid + 1;
            else end = mid - 1;
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int [][]arr={{0, 1, 2, 3, 4},
                     {5, 6, 7, 8, 9},
                     {10,11,12,13,14},
                     {15,16,17,18,19}};
        int target=1;
        System.out.println(Arrays.toString(binary(arr,target)));
    }
}


