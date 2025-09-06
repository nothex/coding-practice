import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Copy {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter size of array");
        int []arr=new int[scanner.nextInt()];
        int []arr2=new int[arr.length];
        System.out.println("Enter the elements");

        for (int i = 0; i <= arr.length-1; i++) {
            arr[i]=scanner.nextInt();
            arr2[i]=arr[i];
        }
        System.out.println("Original Array is "+ Arrays.toString(arr));
        System.out.println("Copy Array is "+Arrays.toString(arr2));
    }
}