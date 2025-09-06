import java.util.*;
public class prac {
    public static void main(String[] args) {
        //for(int[] i:spiralMatrixIII(2,4,0,0))
           // System.out.println(Arrays.toString(i));
     int [][]arr={{0, 6, 8, 9, 11},
                  {20, 22, 28, 29, 31},
                   {36, 38, 50, 61, 63},
                  {64, 66, 100, 122, 128}};
     int row=arr.length,col=arr[0].length,t=36;
     if(row==1)
         binary(arr,0,0,col,t);
     if(arr[0][col/2]==t) result(0,col/2);
     if(arr[1][col/2]==t) result(1,col/2);
     if(arr[0][col/2]<=t) binary(arr,0,0,col/2,t);
        if(arr[0][col/2]>=t) binary(arr,0,col/2,col-1,t);
        if(arr[1][col/2]<=t) binary(arr,1,0,col/2,t);
        else binary(arr,1,col/2,col-1,t);

    }
    public static void result(int i,int j)
    {if(i!=-1)
        System.out.println("Element found at ("+i+","+j+")");
        else System.out.println("Element not found");
    }

    public static void binary(int [][]mat,int row,int col_start,int col_end,int target)
    {
     int col_mid=col_start+(col_end-col_start)/2;
     while(col_start<=col_end)
     { if(mat[row][col_mid]==target) result(row,col_mid);
     else if (mat[row][col_mid]<target) col_start=col_mid+1;
     else col_end=col_mid-1;
     }
     result(-1,0);
     }
     public static void search(int [][]mat,int row_start,int row_end,int col,int target)
     {
         while(row_start<=row_end)
         {int row_mid=row_start+(row_end-row_start)/2;
             if(mat[row_mid][col]==target) result(row_mid,col);
         else if (mat[row_mid][col]<target) row_start=row_mid+1;
         else row_end=row_mid-1;
         }
         result(-1,0);
     }

   /* public static int[][] spiralMatrixIII(int rows, int cols, int rStart, int cStart)
    {int result[][]=new int [rows*cols][2];
        int len=1,d=0,i=0;
        int direct[]={0,1,0,-1,0};

        while(i<rows*cols)
        {
            if(d==0||d==2)
                len++;
            for(int k=0;k<len;k++)
            {if(rStart<rows&&rStart>=0&&cStart<cols&&cStart>=0)
            {
                result[i][0]=rStart;
                result[i][1]=cStart;
                i++;
            }
                rStart+=direct[d];
                cStart+=direct[d+1];
            }

            d=++d%4;
        }
        return result;
    }*/
}