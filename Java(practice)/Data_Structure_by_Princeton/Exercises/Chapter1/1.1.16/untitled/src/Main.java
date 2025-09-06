public class Main {
    public static void main(String[] args) {
//        1.1.16 Give the value of exR1(6):
        System.out.println(exR1(6));
    }
    public static String exR1(int n)
    {
        if (n <= 0) return "";
        return exR1(n-3) + n + exR1(n-2) + n;
    }
}