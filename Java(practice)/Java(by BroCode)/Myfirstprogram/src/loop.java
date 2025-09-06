import java.util.Scanner;

public class loop
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        String name="";
       /* do
        {
            System.out.print("Enter your name :");
            name =scanner.nextLine();
        }while(name.isBlank());
        System.out.println("Hello "+name);
*/
        for(int i=10;i>=0;i-=2)
        {
            System.out.println(i);
        }
        System.out.println("Happy new year!");

    }
}
