import java.util.ArrayList;

public class LinkedList {

    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public Node head;
    public Node tail;
    public int size;

    // add first
    void addFirst(int data) {
        Node newNode = new Node(data);
        if (size == 0) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
        size++;
    }

    // add last
    void addLast(int data) {
        Node newNode = new Node(data);
        if (size == 0) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    // print
    void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
    }

    // add at index
    void addAtIndex(int index, int data) {
        if (index > size || index < 0) {
            System.out.println("Invalid Index");
            return;
        }
        if (index == 0) {
            addFirst(data);
            return;
        }
        if (index == size) {
            addLast(data);
            return;
        }
        Node temp = head;
        int i = 0;

        while (i < (index - 1)) {
            temp = temp.next;
            i++;
        }
        Node newNode = new Node(data);
        newNode.next = temp.next;
        temp.next = newNode;
        size++;

    }

    int removeFirst() {
        int data = -1;
        if (size == 0) {
            System.out.println("Linked List is empty!");
        } else if (size == 1) {
            data = head.data;
            head = tail = null;
            size--;
        } else {
            data = head.data;
            Node temp = head.next;
            head.next = null;
            head = temp;
            size--;
        }
        return data;
    }

    int removeLast() {
        int data = -1;
        if (size == 0) {
            System.out.println("Linked List is Empty!");
        } else if (size == 1) {
            data = head.data;
            head = tail = null;
            size--;
        } else {
            int i = 0;
            Node temp = head;
            while (i < (size - 2)) {
                temp = temp.next;
                i++;
            }
            data = tail.data;
            temp.next = null;
            tail = temp;
            size--;
        }
        return data;
    }

    int removeAtIndex(int index) {
        if (size == 0) {
            System.out.println("Linked List is Empty!");
            return -1;
        }
        if (index >= size || index < 0) {
            System.out.println("Invalid Index");
            return -1;
        }

        if (index == 0) {
            return removeFirst();
        } else if (index == (size - 1)) {
            return removeLast();
        } else {
            int i = 0;
            Node temp = head;
            while (i < (index - 1)) {
                temp = temp.next;
                i++;
            }
            Node nodeToBeDeleted = temp.next;
            int data = nodeToBeDeleted.data;
            temp.next = nodeToBeDeleted.next;
            nodeToBeDeleted.next = null;
            size--;
            return data;
        }
    }

    int search(int key) {
        if (size == 0) {
            System.out.println("Linked List is empty!");
            return -1;
        }
        if (tail.data == key) {
            return (size - 1);
        }

        int i = 0;
        Node temp = head;
        while (temp != null) {
            if (temp.data == key) {
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1;
    }

    int recursiveSearch(int key, Node temp, int i) {
        // base case
        if (temp == null) {
            return -1;
        }

        // work
        if (temp.data == key) {
            return i;
        }
        return recursiveSearch(key, temp.next, i + 1);
    }

    void reverse() {
        Node prev = null;
        Node curr = head;
        tail = head;

        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;

    }

    int removeNthFromEnd(int position) {
        int index = (size - position);
        return removeAtIndex(index);
    }

    Node getMid(Node head) {
        Node slow, fast;
        slow = fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    boolean isPalindrome() {
        if (size == 0 || size == 1) {
            return true;
        }
        // mid
        Node mid = getMid(head);

        // reverse ll from mid
        Node prev = null;
        Node curr = mid;

        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node left = head;
        Node right = prev;

        // compare
        while (right != null) {
            if (left.data != right.data) {
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;
    }

    void removeTheCycle(Node head) {
        Node slow, fast;
        slow = fast = head;
        boolean isCyclePresent = false;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                isCyclePresent = true;
                slow = head;
                break;
            }
        }
        if (isCyclePresent) {
            Node prev = null;
            while (slow != fast) {
                slow = slow.next;
                prev = fast;
                fast = fast.next;
            }
            prev.next = null;
        }
    }

    public static Node getMidNode(Node head) {
        Node slow, fast;
        slow = head;
        fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static Node mergeSort(Node head) {
        // base case
        if (head == null || head.next == null) {
            return head;
        }

        // work
        Node midNode = getMidNode(head);
        Node head2 = midNode.next;
        midNode.next = null;

        Node leftHead = mergeSort(head);
        Node rightHead = mergeSort(head2);

        return merge(leftHead, rightHead);

    }

    public static Node merge(Node leftHead, Node rightHead) {
     Node temp = new Node(-1);
     Node tempHead = temp;

    while (leftHead!=null && rightHead!=null) {
        if(leftHead.data < rightHead.data){
            temp.next = leftHead;
            leftHead = leftHead.next;
            temp = temp.next;
        }else{
            temp.next = rightHead;
            rightHead = rightHead.next;
            temp = temp.next;
        }
    }

    if(leftHead==null){
        while (rightHead!=null) {
            temp.next = rightHead;
            rightHead = rightHead.next;
            temp = temp.next;
        }
    }else{
        while (leftHead!=null) {
            temp.next = leftHead;
            leftHead = leftHead.next;
            temp = temp.next; 
        }
    }

    tempHead = tempHead.next;
    return tempHead;
    }

    public static boolean palindrome(Node head) {
        // mid
        Node mid = getMidNode(head);

        // reverse
        Node prev = null;
        Node curr = mid.next;
        mid.next = null;

        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node leftHead = head;
        Node rightHead = prev;

        while (leftHead != null && rightHead != null) {
            if (leftHead.data != rightHead.data) {
                return false;
            }
            leftHead = leftHead.next;
            rightHead = rightHead.next;
        }

        return true;
    }

    public void deleteNNodeAfterM(int M, int N) {
        Node temp1 = head;
        while (temp1 != null) {
            for (int i = 1; i < M; i++) {
                temp1 = temp1.next;
                if (temp1 == null) {
                    return;
                }
            }
            Node temp2 = temp1;
            for (int i = 1; i <= N; i++) {
                temp2 = temp2.next;
                if (temp2 == null) {
                    temp1.next = null;
                    tail = temp1;
                    return;
                }
            }
            temp1.next = temp2.next;
            if (temp2.next == null) {
                tail = temp1;
            }
            temp1 = temp2.next;
        }
    }

    public void swapNode(int X,int Y){
        Node prevX = null;
        Node nextX = null;
        Node prevY = null;
        Node nextY = null;
        Node nodeX = null;
        Node nodeY =null;
        Node temp = head;
        Node prev = null;

        while (temp!=null) {

            if(temp.data==X){
                nodeX = temp;
                prevX = prev;
                nextX = temp.next;
            }
            if(temp.data==Y){
                nodeY = temp;
                prevY = prev;
                nextY = temp.next;
            }
            prev = temp;
            temp = temp.next;
        }

        if(nodeX==nodeY || nodeX==null || nodeY==null){
            return;
        }

        if(nodeX==tail){
            tail = nodeY;
        }
        if(nodeY==tail){
            tail = nodeX;
        }

        if(nodeX==head){
            if(nextX==nodeY && prevY==nodeX){
                head = nodeY;
                nodeY.next=nodeX;
                nodeX.next=nextY;
                return;
            }
            head = nodeY;
            nodeY.next = nextX;
            prevY.next=nodeX;
            nodeX.next=nextY;
            return;
        }

        if(nodeY==head){
            if(nextY==nodeX && prevX==nodeY){
                head = nodeX;
                nodeX.next=nodeY;
                nodeY.next=nextX;
                return;
            }
            head = nodeX;
            nodeX.next=nextY;
            prevX.next=nodeY;
            nodeY.next=nextX;
            return;
        }

        if(nextY==nodeX && prevX==nodeY){
            prevY.next=nodeX;
            nodeX.next=nodeY;
            nodeY.next=nextX;
            return;
        }

        

        if(nextX==nodeY && prevY==nodeX){
            prevX.next=nodeY;
            nodeY.next=nodeX;
            nodeX.next=nextY;
            return;
        }else{
            prevX.next=nodeY;
            nodeY.next=nextX;
            prevY.next=nodeX;
            nodeX.next=nextY;
            return;
        }
    }

    public void evenOddLL(){
       Node evenHead,evenTail,oddHead,oddTail;
       evenHead = evenTail = oddHead = oddTail = null;
       Node temp = head;

       while (temp!=null) {
            if(temp.data%2==0){
                if(evenHead==null && evenTail==null){
                    evenHead = evenTail = temp;
                }else{
                    evenTail.next = temp;
                    evenTail = temp;
                }
            }else{
                if(oddHead==null && oddTail==null){
                    oddHead = oddTail = temp;
                }else{
                    oddTail.next= temp;
                    oddTail = temp;
                }
            }
            temp = temp.next;
       }

    if(evenHead==null){
        head = oddHead;
        tail = oddTail;
        tail.next=null;
    }
    if(oddHead==null){
        head = evenHead;
        tail = evenTail;
        tail.next=null;
    }

    if(evenHead!=null && oddHead!=null){
        head = evenHead;
        evenTail.next = oddHead;
        tail = oddTail;
        tail.next=null;
    }

    }

    public static Node mergeKLL(ArrayList<Node> arr){
        Node head = merge(arr.get(0), arr.get(1));
        for(int i=2;i<arr.size();i++){
            head = merge(head, arr.get(i));
        }
        return head;
    }

    public static Node mergeKSortedList(ArrayList<Node> lists,int si,int ei){
        if(si==ei){
            return lists.get(si);
        }
        int mid = (si + ei) /2;
        Node leftHead = mergeKSortedList(lists, si, mid);
        Node rightHead = mergeKSortedList(lists, mid+1, ei);
        return merge(leftHead, rightHead);
    }   
    public static void main(String[] args) {

    LinkedList ll1 = new LinkedList();
    ll1.addLast(1);
    ll1.addLast(4);
    ll1.addLast(7);

    LinkedList ll2 = new LinkedList();
    ll2.addLast(2);
    ll2.addLast(5);
    ll2.addLast(8);

    LinkedList ll3 = new LinkedList();
    ll3.addLast(3);
    ll3.addLast(6);
    ll3.addLast(9);

    LinkedList ll4 = new LinkedList();
    ll4.addLast(0);
    ll4.addLast(22);
    ll4.addLast(33);

    ArrayList<Node> arr = new ArrayList<>();
    arr.add(ll1.head);
    arr.add(ll2.head);
    arr.add(ll3.head);
    arr.add(ll4.head);

    Node head = mergeKSortedList(arr,0,arr.size()-1);
    Node temp = head;

    while (temp!=null) {
            System.out.print(temp.data+" ");
            temp = temp.next;
    }
     
    }

}
   