public class HarmonicN {
    public static double Harmonicnumber(int a){
        double sum=0.0;
        for (int i = 1; i <= a; i++) {
            sum+=1.0/i;
        }
        return sum;
    }
}
