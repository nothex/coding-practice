import java.util.*;
public class DisappearedNumbers {
    public static List<Integer> findDisappearedNumbers(int[] nums)
    {
        ArrayList<Integer> li=new ArrayList<>();
        int i=0;
        while(i<nums.length)
        {
            if(i+1==nums[i]||nums[i]==0)
                i++;
            else if(nums[i]==nums[nums[i]-1])
            {nums[i]=0;i++;}

            else {int temp=nums[nums[i]-1];
                nums[nums[i]-1]=nums[i];
                nums[i]=temp;
            }
        }
        for(int j=0;j<nums.length;j++)
        {
            if(nums[j]==0)
                li.add(j+1);
        }
        return li;
    }
    public static void main(String[]args)
    {
        int []arr={4,3,2,7,8,2,3,1};
        System.out.print(findDisappearedNumbers(arr).toString());
    }

}