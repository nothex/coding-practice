import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.StdRandom;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class RandomSeq {
    public static void main(String[] args) throws IOException
    {
        BufferedWriter writer=new BufferedWriter(new FileWriter("data.txt"));

        int N=Integer.parseInt(args[0]);
        double lo=Double.parseDouble(args[1]);
        double hi=Double.parseDouble(args[2]);
        Random random=new Random();
        for(int i=0;i<N;i++){
            double x= lo+(hi-lo)*random.nextDouble();
            writer.write(String.format("%.2f\n",x));
        }
        writer.close();
    }
}
