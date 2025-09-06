public class Main {
    public static void main(String[] args) {
        //Write a recursive static method that computes the value of ln (N !)
        System.out.println(ln(10));
}
    static double ln(int N){
        if(N==0||N==1) return 0;
        return Math.log(N)+ln(N-1);
    }
}