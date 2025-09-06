import edu.princeton.cs.algs4.StdOut;

public class Main {
    public static void main(String[] args) {
        //1.1.7 Give the value printed by each of the following code fragments:
        double t=9.0;
        while(Math.abs(t-9.0/t)>0.01)
            t=(9.0/t+t)/2.0;
       StdOut.printf("%.5f\n",t);
          int sum=0;
          for(int i=1;i<1000;i++)
              for (int j = 0; j < i; j++)
                  sum++;
          StdOut.println(sum);

    }
}