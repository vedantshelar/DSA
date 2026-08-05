

public class LinkedList {

    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
 
    public static Node head;
    public static Node tail;
    public static int size;

    // add first 
    void addFirst(int data){
        Node newNode = new Node(data);
        if(size==0){
            head = tail = newNode;
        }else{
            newNode.next=head;
            head=newNode;
        }
        size++;
    }

    //add last 
    void addLast(int data){
        Node newNode = new Node(data);
        if(size==0){
            head = tail = newNode;
        }else{
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    //print
    void print(){
        Node temp = head;
        while (temp!=null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    //add at index 
    void addAtIndex(int index,int data){
        if(index > size || index < 0){
            System.out.println("Invalid Index");
            return;
        }
        if(index==0){
            addFirst(data);
            return;
        }
        if(index==size){
            addLast(data);
            return;
        }
        Node temp = head;
        int i=0;

        while (i<(index-1)) {
            temp = temp.next;
            i++;
        }
        Node newNode = new Node(data);
        newNode.next=temp.next;
        temp.next = newNode;
        size++;

    }

    int removeFirst(){
        int data =-1;
        if(size==0){
            System.out.println("Linked List is empty!");
        }else if(size==1){
            data = head.data;
            head = tail = null;
            size--;
        }else{
            data = head.data;
            Node temp = head.next;
            head.next=null;
            head = temp;
            size--;
        }
        return data;
    }

    int removeLast(){
        int data = -1;
        if(size==0){
            System.out.println("Linked List is Empty!");
        }else if(size==1){
            data = head.data;
            head = tail =null;
            size--;
        }else{
            int i=0;
            Node temp = head;
            while (i<(size-2)) {
                temp = temp.next;
                i++;
            }
            data = tail.data;
            temp.next=null;
            tail = temp;
            size--;
        }
        return data;
    }

    int removeAtIndex(int index){
        if(size==0){
            System.out.println("Linked List is Empty!");
            return -1;
        }
        if(index >= size || index < 0){
            System.out.println("Invalid Index");
            return -1;
        }

        if(index==0){
            return removeFirst();
        }else if(index==(size-1)){
            return removeLast();
        }else{
            int i=0;
            Node temp = head;
            while (i<(index-1)) {
                temp = temp.next;
                i++;
            }
            Node nodeToBeDeleted = temp.next;
            int data = nodeToBeDeleted.data;
            temp.next = nodeToBeDeleted.next;
            nodeToBeDeleted.next=null;
            size--;
            return data;
        }
    }

    int search(int key){
        if(size==0){
            System.out.println("Linked List is empty!");
            return -1;
        }
        if(tail.data==key){
            return (size-1);
        }

        int i=0;
        Node temp = head;
        while (temp!=null) {
            if(temp.data==key){
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1;
    }

    int recursiveSearch(int key,Node temp,int i){
        //base case 
        if(temp==null){
            return -1;
        }

        //work
        if(temp.data==key){
            return i;
        }
        return recursiveSearch(key, temp.next, i+1);
    }

    void reverse(){
        Node prev = null;
        Node curr = head;
        tail = head;

        while (curr!=null) {
            Node next = curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        head=prev;

    }

    int removeNthFromEnd(int position){
        int index = (size-position);
        return removeAtIndex(index);
    }

    Node getMid(Node head){
        Node slow,fast;
        slow = fast = head;
        while (fast!=null && fast.next!=null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    boolean isPalindrome(){
        if(size==0 || size==1){
            return true;
        }
        //mid
        Node mid = getMid(head);

        //reverse ll from mid
        Node prev = null;
        Node curr = mid;

        while (curr!=null) {
            Node next = curr.next;
            curr.next =prev;
            prev = curr;
            curr=next;
        }

        Node left = head;
        Node right = prev;

        //compare 
        while (right!=null) {
            if(left.data!=right.data){
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;
    }

 void removeTheCycle(Node head){
    Node slow,fast;
    slow = fast = head;
    boolean isCyclePresent=false;

    while (fast!=null && fast.next!=null) {
        slow=slow.next;
        fast = fast.next.next;
        if(slow==fast){
            isCyclePresent=true;
            slow = head;
            break;
        }
    }
    if(isCyclePresent){
        Node prev =null;
        while (slow!=fast) {
            slow=slow.next;
            prev = fast;
            fast = fast.next;
        }
        prev.next=null;
    }
 }

 public static Node getMidNode(Node head){
    Node slow,fast;
    slow = head;
    fast = head.next;
    while (fast!=null && fast.next!=null) {
        slow = slow.next;
        fast = fast.next.next;
    }
    return slow;
 }

 public static Node merge(Node L,Node R){
    Node temp = new Node(-1);
    Node tempHead = temp;

    while (L!=null && R!=null) {
        if(L.data < R.data){
            temp.next=L;
            L=L.next;
            temp=temp.next;
        }else{
            temp.next=R;
            R=R.next;
            temp=temp.next;
        }
    }

    if(L==null){
        while (R!=null) {
            temp.next=R;
            R=R.next;
            temp=temp.next;
        }
    }else{
        while (L!=null) {
            temp.next=L;
            L=L.next;
            temp=temp.next;
        }
    }
    tempHead=tempHead.next;
    return tempHead;
 }

 public Node mergeSort(Node head){
    //base condition
    if(head==null || head.next==null){
        return head;
    }

    //work
    Node midNode = getMidNode(head);
    Node head2 = midNode.next;
    midNode.next=null;
    Node leftHead = mergeSort(head);
    Node rightHead = mergeSort(head2);
    return merge(leftHead,rightHead);

 }
    public static void main(String[] args) {

        LinkedList ll = new LinkedList();

        ll.addLast(5);
        ll.addLast(7);
        ll.addLast(10);
        ll.addFirst(2);
        ll.addFirst(6);

        head = ll.mergeSort(head);

        ll.print();
    

    }
    
}
