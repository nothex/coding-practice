import java.util.Arrays;

public class selection_sort {
    public static void main(String[] args) {
        int[] arr = {2,-32,0,72,1};
        int max = Integer.MIN_VALUE;
        int last = arr.length - 1, index = -1;
        for (int i = arr.length - 1; i >= 0; i--) {
            for (int j = 0; j <= i; j++) {
                if (max < arr[j]) {
                    max = arr[j];
                    index = j;
                }
            }
                int temp = arr[i];
                arr[i] = max;
                arr[index] = temp;
                max = Integer.MIN_VALUE;
            }

        System.out.println(Arrays.toString(arr));
    }
}
