public class DRBS {
    public static int search(int[] nums, int target) {
        int pi = pivot(nums);
        if (pi == -1)
            return binary(nums, 0, nums.length - 1, target);
        else if (nums[pi] == target)
            return pi;
        else if (nums[0] > target)
            return binary(nums, pi + 1, nums.length - 1, target);
        else return binary(nums, 0, pi, target);
    }

    public static int pivot(int []nums) {
        int s = 0;
        int e = nums.length - 1;
        while (s < e) {
            int mid = s + (e - s) / 2;
            if(mid>s&&nums[mid]<nums[mid-1])
                return mid-1;
            if(mid<e&&nums[mid]>nums[mid+1])
                return mid;
            if(nums[mid]==nums[s]&&nums[mid]==nums[e]) {
                if (nums[s] > nums[s + 1]) return s;
                s++;
                if (nums[e] < nums[e - 1]) return e - 1;
                e--;
            }
            else if(nums[s]<nums[mid]||(nums[s]==nums[mid])&&nums[mid]>nums[e])
                    s=mid+1;
                else e=mid-1;
        }
        return -1;
    }

    public static int binary(int[] nums, int s, int e, int t) {
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (nums[mid] == t)
                return mid;
            else if (nums[mid] < t)
                s = mid + 1;
            else e = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int arr[]={2,9,2,2};
        System.out.println(pivot(arr));
    }
}
