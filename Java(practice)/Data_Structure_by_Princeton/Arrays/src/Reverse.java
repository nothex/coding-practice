import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Reverse {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter size of array");
        int []arr=new int[scanner.nextInt()];
        System.out.println("Enter the elements");
        for (int i = 0; i <=arr.length-1; i++) {
            arr[i]=scanner.nextInt();
        }
        System.out.println("Maximum number is "+ Arrays.toString(arr));
        for (int i = 0; i < arr.length/2 ; i++)
        {
         int temp=arr[i];
         arr[i]=arr[arr.length-1-i];
         arr[arr.length-1-i]=temp;
        }
        System.out.println("Reversed Array is "+Arrays.toString(arr));
    }
}