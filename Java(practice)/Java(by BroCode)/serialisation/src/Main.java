import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
 User user = new User();
 user.name= "Bro Code";
 user.password="password123";
 user.sayHello();

        FileOutputStream fileOut= new FileOutputStream("UserInfo.ser");
        ObjectOutputStream out = new ObjectOutputStream(fileOut);
        out.writeObject(user);
        out.close();
        fileOut.close();
        System.out.println("object info saved! :)");
        long serialVerionUID = ObjectStreamClass.lookup(user.getClass()).getSerialVersionUID();
        System.out.println(serialVerionUID);
    }
}