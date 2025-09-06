import edu.princeton.cs.algs4.StdOut;

public class Main {
    public static void main(String[] args) {
//1.1.19 Run the following program on your computer:

        long[] store = new long[100];
        store[0] = 0;
        store[1] = 1;
        for (int N = 0; N < 100; N++) {

            StdOut.println(N + " " + F(N, store));
        }
    }
    public static long F(int N,long[]store) {

        if (N == 0) return store[0];
        if (N == 1) return store[1];
        if(store[N]!=0)
            return store[N];
        store[N]= F(N - 1,store) + F(N - 2,store);
      return store[N];
    }
    public static long F(int N)
    {
        if (N == 0) return 0;
        if (N == 1) return 1;
        return F(N-1) + F(N-2);
    }
}
