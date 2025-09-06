public class Link {
    private Node head;
    private Node tail;
    private int size;

    Link() {
        this.size = 0;
    }

    public void insertFirst(int val) {
        Node node = new Node(val);
        node.next = head;
        head = node;
        if (tail == null) {
            tail = head;
        }
        size++;
    }

    public void insertLast(int val) {
        if (tail == null) {
            insertFirst(val);
            return;
        }
        Node node = new Node(val);
        tail.next=node;
        tail = node;
        size++;

    }

    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.value + " -> ");
            temp = temp.next;
        }
        System.out.println("END");
    }

    public void insertIndex(int value, int index) {
        int i = 0;
        Node temp = head;
        if (index == 0)
            insertFirst(value);
        else if (index == size)
        {insertLast(value);}
        else {
            while (i < index - 1 && temp != null) {
                temp = temp.next;
                i++;
            }
            Node node = new Node(value);
            node.next=temp.next;
            temp.next=node;


        }
    }
}



