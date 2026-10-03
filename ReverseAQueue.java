import java.util.Queue;
import java.util.LinkedList;

public class ReverseAQueue {

    public static void reverseAQueue(Queue<Integer> queue){
        //base case
        if(queue.isEmpty()){
            return;
        }

        int front = queue.remove();
        reverseAQueue(queue);
        queue.add(front);
    }
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(1);
        queue.add(2);
        queue.add(3);
        queue.add(4);
        queue.add(5);
        reverseAQueue(queue);

        // printing reversed queue

        while (!queue.isEmpty()) {
            System.out.println(queue.remove());
        }

    }
}
