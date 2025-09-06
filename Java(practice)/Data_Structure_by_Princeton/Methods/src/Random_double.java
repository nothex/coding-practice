import edu.princeton.cs.algs4.StdRandom;

public class Random_double {
    public static double uniform(double a,double b){
        return a+ StdRandom.random()*(b-a);
    }
}
