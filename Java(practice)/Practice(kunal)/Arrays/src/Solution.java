import java.util.*;
public class Solution {
    public static int firstMissingPositive(int[] nums) {
        int n = nums.length;

        // First pass: replace negative numbers and numbers greater than n with 1
        for (int i = 0; i < n; i++) {
            if (nums[i] <= 0 || nums[i] > n) {
                nums[i] = 1;
            }
        }

        // Second pass: flip the sign of the number at the index equal to its absolute value
        for (int i = 0; i < n; i++) {
            int absNum = Math.abs(nums[i]);

            // If the number is positive, flip its sign
            if (absNum > 0 && absNum <= n) {
                nums[absNum - 1] = -nums[absNum - 1];
            }
        }

        // Third pass: find the first positive number
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                return i + 1;
            }
        }

        return n + 1;
    }


    public static void main(String[] args) {
        int[] arr = {3,4,-1,1};
        System.out.println(firstMissingPositive(arr));
    }
}