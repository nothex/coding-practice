import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
       // pattern1(4,0);
        //pattern2(3,0);
        int []arr={1,4,3,5};
        //bubblesort(arr, arr.length-1,0 );
        selectionsort(arr, arr.length-1,0,0 );
        System.out.println(Arrays.toString(arr));
    }
    static void pattern1(int row,int col) {
        if(row==0) return;
        if (col < row) {
            System.out.print(" * ");
            pattern1(row,col+1);
        } else {System.out.println();
               pattern1(row-1,0);
        }
    }
    static void pattern2(int row,int col) {
        if(row==0) return;
        if (col < row) {
            pattern2(row,col+1);
            System.out.print(" * ");
        } else {pattern2(row-1,0);
            System.out.println();
        }
    }
    static void bubblesort(int []arr,int row,int col) {
        if (row == 0) return;
        if (col < row )
        {if(arr[col] > arr[col+1]){
            int temp = arr[col];
            arr[col] = arr[col+1];
            arr[col+1] = temp;}
            bubblesort(arr, row, col + 1);
        } else {
            bubblesort(arr, row - 1, 0);
        }
    }
    static void selectionsort(int []arr,int row,int col,int max) {
        if (row == 0) return;
        if (col < row ) {
            if (arr[max]< arr[col]) selectionsort(arr, row, col + 1,col);
            else selectionsort(arr, row, col+1,max);
        } else {
            int temp=arr[max];
            arr[max]=arr[row-1];
            arr[row-1]=temp;
            selectionsort(arr,row-1,0,0);
        }
        }
    }