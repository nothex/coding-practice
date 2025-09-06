public class Main {
    public static void main(String[] args) {
        double a=(1-Math.random())*10,b=(1-Math.random())*10,c=(1-Math.random())*10,t;
        if (a > c) { t = a; a = c; c = t;
            System.out.println(a+","+c + " first");}
        else {
            t = c; c = a; a = t;
            System.out.println(a+","+c+ " second");
        }
        if (b > c) { t = b; b = c; c = t;
            System.out.println(b +","+c+ " first");}
        else {
            t = c; c = b; b = t;
            System.out.println(a+","+c+ " second");
        }

    }
}