public class printf
{
    public static void main(String[] args) {
        boolean myBoolean = true ;
        char myChar= '@';
        String myString="Bro";
        int myInt= 50;
        double myDouble=1000;
        //System.out.printf("%b",myBoolean);
        //System.out.printf("%c",myChar);
        //System.out.printf("%f",myDouble);
        //System.out.printf("%d",myInt);
        //System.out.printf("%s",myString);
        //System.out.printf("Hello %-1s",myString);
        //System.out.printf("You have this much money %.2f",myDouble);
        System.out.printf("You have this much money %,.2f",myDouble);
    }
}
