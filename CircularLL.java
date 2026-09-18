public class CircularLL {

    public Node head = null;
    public Node tail = null;
    public int size = 0;

    class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    public void addLast(int data){
        Node newNode = new Node(data);
        if(head==null){
            head = tail = newNode;
            newNode.next = head;
        }else{
            tail.next=newNode;
            newNode.next=head;
            tail = newNode;
        }
        size++;
    }

    public void addFirst(int data){
        Node newNode = new Node(data);
        if(head==null){
            head = tail = newNode;
            newNode.next = head;
        }else{
            tail.next=newNode;
            newNode.next=head;
            head = newNode;
        }
        size++;
    }

    public void removeLast(){
        if(head==null){
            return;
        }
        if(head==tail){
            head = tail =null;
        }else{
            Node temp = head;
            while (temp.next!=tail) {
                    temp = temp.next;
            }
            tail.next=null;
            temp.next=head;
            tail = temp;
        }size--;

    }

    public void print(){
        Node temp = head;
        do{
            System.out.print(temp.data+"->");
            temp = temp.next;
        }while(temp!=head);
    }
    public static void main(String[] args) {

        CircularLL ll = new CircularLL();

        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addFirst(5);

        ll.print();

    }
}
