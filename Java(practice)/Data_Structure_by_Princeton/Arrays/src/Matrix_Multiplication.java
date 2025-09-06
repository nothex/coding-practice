import java.util.Arrays;
import java.util.Scanner;

public class Matrix_Multiplication {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter side for a square matrix");
        int row=scanner.nextInt();
        System.out.println("Enter the elements");
        int [][]arr=new int[row][row];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < row; j++) {
                arr[i][j]=scanner.nextInt();
            }
        }
        System.out.println("Original Matrix is\n");
        for (int []r:arr) {
            System.out.println(Arrays.toString(r)+"\n");
        }
        int [][]product=new int[row][row];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < row; j++) {
                for (int k = 0; k <row; k++) {
                    product[i][j]+=arr[i][k]*arr[k][j];
                }
            }
        }
        System.out.println("Self Product Matrix is ");
        for(int []p:product)
        {
            System.out.println(Arrays.toString(p)+"\n");
        }
    }
}
