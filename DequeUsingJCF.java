import java.util.Deque;
import java.util.LinkedList;

public class DequeUsingJCF {
    public static void main(String[] args) {
        Deque<Integer> deque = new LinkedList<>();
        deque.addFirst(1);
        deque.addFirst(2);
        deque.addFirst(3);
        deque.addLast(4);
        deque.addLast(5);
        deque.removeLast();

        System.out.println(deque.peekFirst());
        System.out.println(deque.peekLast());
    }
}
