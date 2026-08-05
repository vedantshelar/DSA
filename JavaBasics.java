import java.util.LinkedList;

public class JavaBasics{
  public static void main(String args[]){

    LinkedList<Integer> ll = new LinkedList<>();

    ll.add(1);
    ll.add(2);
    ll.add(3);
    ll.addFirst(4);
    ll.addLast(5);
    ll.add(1,0);
    ll.set(2, 11);

    System.out.println(ll.size());

    
  }
}