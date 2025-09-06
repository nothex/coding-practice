import edu.princeton.cs.algs4.StdRandom;

public class Random_shuffle_in_array {
    public static void shuffle(double[]a){
        int N=a.length;
        for(int i=0;i<N;i++){
            //Exchange a[i] with random element in a[i..N]
            int r=i+ StdRandom.uniform(N-i);
            double temp=a[i];
            a[i]=a[r];
            a[r]=temp;
        }
    }
}
