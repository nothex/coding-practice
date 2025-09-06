public class start {
    public static void main(String[] args) {

        //pattern1(5);
        //pattern2(5);
        //pattern3(5);
        //pattern4(5);
        //pattern5(5);
        //pattern6(5);
        //pattern7(5);
        //pattern8(10);
        pattern9(9);
    }

    public static void pattern1(int k) {
        for (int i = 0; i < k; i++) {
            for (int j = 0; j < k; j++)
                System.out.print("*");
            System.out.println();
        }
    }

    public static void pattern2(int k) {
        for (int i = 0; i < k; i++) {
            for (int j = 0; j < i; j++)
                System.out.print("*");
            System.out.println();
        }
    }

    public static void pattern3(int k) {
        for (int i = k; i > 0; i--) {
            for (int j = 0; j < i; j++)
                System.out.print("*");
            System.out.println();
        }
    }

    public static void pattern4(int k) {
        for (int i = 1; i <= k; i++) {
            for (int j = 1; j <= i; j++)
                System.out.print(j+" ");
            System.out.println();
        }
    }
    public static void pattern5(int k) {
        pattern2(k);
        pattern3(k);
    }

    public static void pattern6(int k) {
        int count = 1;
        for (int i = k; i >= 0; i--) {
            for (int j = 0; j <= k; j++) {
                if (j > i) {
                    System.out.print("*");
                    count--;
                } else System.out.print(" ");
            }
            System.out.println();
        }
    }

    public static void pattern7(int k) {

        for (int i = 0; i < k; i++) {
            for (int j = 0; j < k; j++) {
                if (j >= i)
                    System.out.print("*");
                else System.out.print(" ");
            }
            System.out.println();
        }
    }


    public static void pattern8(int k) {
        if(k%2==0)
            k+=1;
        int mid=k/2,count=0,cou=k-1;

        for (int i = 0; i<k;i++) {
            if(count<k-cou/2) {
                for (int j = 0; j < k; j++) {
                    if ((j >= mid - count) && (j <= mid + count)) {
                        System.out.print("*");
                    } else System.out.print(" ");
                }
                System.out.println();
                count++;
            } else
            System.out.println();
        }
    }
    public static void pattern9(int k) {
        if(k%2==0)
            k+=1;
        int s=0,count=0,cou=k-1,e=k-1;

        for (int i = 0; i<k;i++) {
            if(count<k-cou/2) {
                for (int j = 0; j <= k; j++) {
                    if ((j >= s ) && (j <= e )) {
                        System.out.print("*");
                    } else System.out.print(" ");
                }
                System.out.println();

                s++;
                e--;
            } else
                break;
        }
    }
}
