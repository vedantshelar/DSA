public class DoublyLL {

    public Node head=null;
    public Node tail=null;
    public int size = 0;

    class Node{
        int data;
        Node next;
        Node prev;
        
        public Node(int data){
            this.data = data;
            this.next= null;
            this.prev = null;
        }
    }

    public void addLast(int data){
        Node newNode = new Node(data);

        if(head==null){
            head = tail = newNode;
        }else{
            tail.next=newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
        return;
    }
    
    public void printForward(){
        Node temp = head;
        while (temp!=null) {
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
    }

    public void printBackword(){
        Node temp = tail;
        while (temp!=null) {
            System.out.print(temp.data+"->");
            temp = temp.prev;
        }
    }

    public static void main(String[] args) {
        DoublyLL ll = new DoublyLL();
        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);

    }
}
