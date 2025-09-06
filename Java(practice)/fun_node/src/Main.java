import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the current health of the node");
        double c = sc.nextDouble();
        System.out.println("Enter the attack done by shogun");
        double a = sc.nextDouble();
        System.out.println("Enter the time passed since the initial attack in seconds");
        double e=sc.nextDouble();
        System.out.println("Enter the current grace");
        double g=sc.nextDouble();

        double b = c * 150 / a-e;

            System.out.println("You have " + (int) (b / 60) + " minute and " + (int) (b % 60) + " seconds  left before half health of the node is secured by your enemy ");
            if(b>0) {
                System.out.println("Attack needed to overpower is " + (150 / (150 / a - e / c) ));
                System.out.println("Power needed  is " + (150 / (150 / a - e / c)/(1-g/100)));
            }else System.out.println("Half health of the node has been taken by your enemy");
        }
    }
