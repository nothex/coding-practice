public class doublylinklist {
    Node head;
    doublylinklist()
    {
        this.head=null;
    }
    public void insert(int val){
        Node newnode=new Node(val);
        if(head==null)
        {
            head=newnode;
            return ;
        }
        Node temp=head;
        while(temp.next!=null)
        {
          temp=temp.next;
        }
        temp.next=newnode;
        newnode.prev=temp;
    }
    public void display(){
        Node temp=head;
        while(temp.next!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.print(temp.data+"->NULL");
    }
    public void delete(int val){
        if(head==null){
            System.out.print("Undeflow,list is empty"); return;}
        if(head.data==val) {
            head = head.next;
            if(head!=null)
            head.prev = null;
            return ;
        }
        Node temp=head;
        while(temp!=null&&temp.data!=val){
            temp=temp.next;
        }
        if(temp==null) {
            System.out.print("Element not found");
        return ;}
        if(temp.next!=null)
            temp.next.prev=temp.prev;
        if(temp.prev!=null)
    temp.prev.next=temp.next;
}
}
