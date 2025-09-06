import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //1.1.5 Write a code fragment that prints true if the double variables x and y are both
//        strictly between 0 and 1 and false otherwise.
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter two doubles");
        double x=scanner.nextDouble();
        double y=scanner.nextDouble();
        if((x>0.0&&x<1.0) && (x>0.0&&x<1.0))
            System.out.println(true);
        else System.out.println(false);

    }
}