public class QueueUsingLinkedList {
    public static  class Node{
        int data;
        Node next;

        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    public static  class Queue{
        Node head = null;
        Node rear = null;

        public void add(int data){
            Node newNode = new Node(data);

            if(head==null){
                head = newNode;
                rear = newNode;
                return ;
            }

            rear.next = newNode;
            rear = newNode;
        }

        public int remove(){
            if(head==null){
                return  -1;
            }
            int data = head.data;
            head = head.next;
            return data;
        }

        public int peek(){
            if(head==null){
                return  -1;
            }
            return head.data;
        }

        public void print(){
            Node temp = head;
            System.out.println("===========");
            while (temp!=null) {
                System.out.println(temp.data);
                temp = temp.next;
            }

            System.out.println("===========");
        }
    }

    public static void main(String args[]){
        Queue queue = new Queue();
        queue.add(1);
        queue.add(2);
        queue.add(3);
        queue.add(4);
        queue.print();
        queue.remove();
        queue.remove();
        queue.remove();
        queue.remove();
        queue.add(1);
        queue.add(2);
        queue.add(3);
        queue.add(4);
        queue.print();
    }
}
