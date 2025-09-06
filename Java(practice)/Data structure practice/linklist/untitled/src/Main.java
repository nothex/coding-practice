class Main{
    public static void main(String[] args) {
        linklist list1=new linklist();
        list1.insert(5);
        list1.insert(3);
        list1.insert(1);
        list1.display();
        System.out.println();
        System.out.println("Size is "+list1.size());
        list1.delete(5);
        list1.display();
    }
}