import java.util.ArrayList;
import java.util.Scanner;

public class Maximum_value {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter size of array");
        int []arr=new int[scanner.nextInt()];
        System.out.println("Enter the elements");
        int max= Integer.MIN_VALUE;
        for (int i = 0; i <= arr.length-1; i++) {
            arr[i]=scanner.nextInt();
            if(arr[i]>max) max=arr[i];
        }
        System.out.println("Maximum number is "+max);
    }
}