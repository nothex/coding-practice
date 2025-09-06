import edu.princeton.cs.algs4.StdDraw;
import edu.princeton.cs.algs4.StdRandom;

public class discrete_distribution {
    public static int discrete(double[]a){
        //Entries in a[] must sum to 1.
        double r= StdRandom.random();
        double sum=0.0;
        for(int i=0;i< a.length;i++){
            sum+=a[i];
            if (sum>=r) return i;
        }
        return -1;
    }
}
