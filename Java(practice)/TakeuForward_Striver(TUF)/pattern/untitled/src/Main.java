public class Main {
    public static void main(String[] args) {
        //pattern1(5);
        //pattern2(5);
        //pattern3(5);
        //pattern4(5);
        //pattern5(5);
        //pattern6(5);
        //pattern7(5);
        //pattern8(5);
        //pattern9(5);
        //pattern10(5);
        //pattern11(5);
        //pattern12(5);
        //pattern13(5);
        //pattern14(5);
        //pattern15(5);
        //pattern16(5);
        //pattern17(5);
        //pattern18(4);
        //pattern19(5);
        //pattern20(5);
        //pattern21(5);
        pattern22(5);

    }
    static void pattern1(int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void pattern2(int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void pattern3(int n){
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <=i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
    static void pattern4(int n){
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <=i; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }
    static void pattern5(int n){
        for (int i = n; i>0; i--) {
            for (int j = 1; j <=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void pattern6(int n){
        for (int i = n; i>0; i--) {
            for (int j = 1; j <=i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
    static void pattern7(int n){
        for (int i = n; i>0; i--) {
            for (int j = 0; j < i - 1; j++) {
                System.out.print(" ");
            }
            int k = n - i + 1;
            int count = 1;
            while ((2 * k - 1) >= count) {
                count++;
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void pattern8(int n){
        for (int i = n; i>0; i--) {
            for (int j = 0; j < 2*i-1 ; j++) {
                System.out.print("*");
            }
            System.out.println();
            int k = n - i + 1;
            int count = 1;
            while (k >= count) {
                count++;
                System.out.print(" ");
            }
        }
    }
        static void pattern9(int n){
            pattern7(n);
            pattern8(n);
        }
        static void pattern10(int n){
        pattern2(n);
        pattern5(n-1);
        }
    static void pattern11(int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <=i; j++) {
                if((i+j)%2==0)
                System.out.print("1");
                else System.out.print("0");
               }
            System.out.println();
        }
    }
    static void pattern12(int n){
        String s="";
        for (int i = 1; i < n; i++) {
            s+=i;
        }
        String r="";
        for (int i = n-1; i > 0; i--) {
            r+=i;
        }
        for (int i = n; i > 0; i--) {
            System.out.print(s.substring(0,n-i));
            for (int j = 0; j<2*(i-1); j++) {
                System.out.print(" ");
            }
            System.out.print(r.substring(i-1,n-1));
            System.out.println();
        }
    }
    static void pattern13(int n){
        int count=0;
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <=i; j++) {

                ++count;
                System.out.print(count+" ");
            }
            System.out.println();
        }
    }
    static void pattern14(int n){
        for (int i = 0; i <n; i++) {
            for (int j = 0; j <=i; j++) {
                System.out.print((char)(65+j));
            }
            System.out.println();
        }
    }
    static void pattern15(int n){
        for (int i = n; i>0; i--) {
            for (int j = 0; j <i; j++) {
                System.out.print((char)(65+j));
            }
            System.out.println();
        }
    }
    static void pattern16(int n){
        for (int i = 0; i <n; i++) {
            for (int j = 0; j <=i; j++) {
                System.out.print((char)(65+i));
            }
            System.out.println();
        }
    }
    static void pattern17(int n){

        for (int i = n; i>0; i--) {
            int temp=0;
            for (int j = 0; j < i - 1; j++) {
                System.out.print(" ");
            }
            int k = n - i + 1;
            int count = 1;
            int count2=k-1;
            while ((2 * k - 1) >= count) {
                if(count<=k)
                System.out.print((char) (65 + count-1));
                else if(count2>=0) {
                    System.out.print((char) (65 + (2 * k - count - 1)));

                }count++;
            }
            System.out.println();

        }
    }
    static void pattern18(int n){
        for (int i=n; i>=0;i--) {
            for (int j = i; j<=n ; j++) {
                System.out.print((char)(65+j));
            }
            System.out.println();
        }
    }
    static void pattern19(int n) {
        int inis=0;
        for(int i=0;i<n;i++)
        {
            for (int j = 0; j <n-i; j++) {
                System.out.print("*");
            }
            for (int j = 0; j < inis; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j <n-i; j++) {
                System.out.print("*");
            }
            inis+=2;
            System.out.println();
        }
        inis=2*n-2;
        for(int i=0;i<n;i++)
        {
            for (int j = n-i; j<=n; j++) {
                System.out.print("*");
            }
            for (int j = 0; j < inis; j++) {
                System.out.print(" ");
            }
            for (int j = n-i; j<=n; j++) {
                System.out.print("*");
            }
            inis-=2;
            System.out.println();
        }
    }
    static void pattern20(int n) {
        int inis=2*n-2;
        for(int i=0;i<n;i++)
        {
            for (int j = n-i; j<=n; j++) {
                System.out.print("*");
            }
            for (int j = 0; j < inis; j++) {
                System.out.print(" ");
            }
            for (int j = n-i; j<=n; j++) {
                System.out.print("*");
            }
            inis-=2;
            System.out.println();
        }
        inis=2;
        for(int i=0;i<n-1;i++)
        {
            for (int j = 0; j <n-i-1; j++) {
                System.out.print("*");
            }
            for (int j = 0; j < inis; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j <n-i-1; j++) {
                System.out.print("*");
            }
            inis+=2;
            System.out.println();
        }

    }
    static void pattern21(int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if(i==0||i==n-1||j==n-1||j==0)
                    System.out.print("*");
                else System.out.print(" ");
            }
            System.out.println();
        }
    }
    static void pattern22(int n) {
        // Outer loop for no. of rows
        for (int i = 0; i < 2 * n - 1; i++) {

            // inner loop for no. of columns.
            for (int j = 0; j < 2 * n - 1; j++) {

                // Initialising the top, down, left and right indices of a cell.
                int top = i;
                int bottom = j;
                int right = (2 * n - 2) - j;
                int left = (2 * n - 2) - i;

                // Min of 4 directions and then we subtract from n
                // because previously we would get a pattern whose border
                // has 0's, but we want with border N's and then decrease inside.
                System.out.print(n - Math.min(Math.min(top, bottom), Math.min(left, right)) + " ");
            }

            // As soon as the numbers for each iteration are printed, we move to the
            // next row and give a line break otherwise all numbers
            // would get printed in 1 line.
            System.out.println();
        }
    }
    }
