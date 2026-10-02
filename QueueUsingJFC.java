import java.util.Queue;
import java.util.LinkedList;

public class QueueUsingJFC {
    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();

        //add elements at the end
        queue.add(1);
        queue.add(2);
        queue.add(3);
        queue.add(4);

        //remove front element 
        queue.remove();

        System.out.println("Front : "+queue.peek());

        while (!queue.isEmpty()) {
            System.out.println(queue.remove());
        }

        //view size of queue
        System.out.println("Size : "+queue.size());
        
    }
}
