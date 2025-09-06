import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Link n= new Link();
        n.insertFirst(3);
        n.insertFirst(2);
        n.insertFirst(8);
        n.insertFirst(17);
        n.display();
        n.insertLast(9);
        n.display();
        n.insertIndex(43,3);
        n.display();



    }
}