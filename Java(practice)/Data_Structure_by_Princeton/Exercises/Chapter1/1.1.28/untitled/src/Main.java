import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the entries");
        int ent=scanner.nextInt();
        System.out.println("Enter the range");
        int rang=scanner.nextInt();
        int []data=whitelist(ent,rang);
        Arrays.sort(data);
        System.out.println("Data set with duplicates is "+Arrays.toString(data));
        int count=0;
        for (int i = 0; i < data.length; i++) {
            if(binary(i+1,data[i],data)&&data[i]!=-1) {
                int key=data[i];
                int b=i;
                int f=i;

                while(b!=-1&&data[b]==key) {
                    data[b] = -1;
                count++;
                 b--;
                }while(f!=data.length&&data[f]==key) {
                    data[f] = -1;
                    count++;
                    f++;
                }
            }

        }


        int []result=new int[data.length-count];
        int k=0;
        for (int datum : data) {
            if (datum != -1) {
                result[k] = datum;
                k++;
            }
        }

        System.out.println("Data set without duplicates is "+Arrays.toString(result));
    }
    static int[] whitelist(int entries, int range) {
        int[] data = new int[entries];
        for (int i = 0; i < entries; i++) {
            data[i] = (int) (Math.random() * (range + 1));
        }
        return data;
    }
    static boolean binary(int s,int key,int []arr){
        int e=arr.length-1;

        while (s<=e)
        {   int mid= s+(e-s)/2;
            if(arr[mid]==key) return true;
            else if (arr[mid]>key)
                e=mid-1;
            else s=mid+1;
        }
        return false;
    }

}