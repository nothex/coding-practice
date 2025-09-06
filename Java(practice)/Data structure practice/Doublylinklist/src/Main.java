public class Main {
    public static void main(String[] args) {
        doublylinklist list1=new doublylinklist();
        for (int i = 0; i < 25; i++) {
            list1.insert(i);
        }
        list1.display();
        System.out.println();
        for (int i = 0; i < 25; i++) {
            if(i%2==0)
                list1.delete(i);
        }
        list1.display();
    }
}