public class linklist {
    Node head;
    linklist(){
        this.head=null;
    }
    public void insert(int val){
        Node newnode=new Node(val);
        if(head==null)
        {head=newnode;
        return;}
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newnode;
    }
    public void display(){
        if(head==null)
        {System.out.println("List is empty");
            return;}
        Node temp=head;
        while(temp.next!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.print(temp.data+"->NULL");
    }
    public int size() {
        int i = 0;
        Node temp = head;
        while (temp != null) {
            i++;
            temp = temp.next;
        }
        return i;
    }
    public void delete(int val)
    {   if(head==null)
        System.out.println("Underflow list is empty");
        if(head.data==val)
            head=head.next;
        Node temp=head;
        while(temp.next!=null&&temp.next.data!=val)
            temp=temp.next;
        if(temp.next==null)
            System.out.println("Element not found");
        else temp.next=temp.next.next;
    }

}
