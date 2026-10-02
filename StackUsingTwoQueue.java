import java.util.Queue;
import java.util.LinkedList;

public class StackUsingTwoQueue {

    public static Queue<Integer> queue1 = new LinkedList<>();
    public static Queue<Integer> queue2 = new LinkedList<>();

    public static void add(int x){
        if(!queue1.isEmpty()){
            queue1.add(x);
        }else{
            queue2.add(x);
        }
    }

    public static int remove(){
        if(!queue1.isEmpty()){
            while (!queue1.isEmpty()) {
                int data = queue1.remove();
                if(queue1.isEmpty()){
                    return data;
                }
                queue2.add(data);
            }
        }else{
            while (!queue2.isEmpty()) {
                int data = queue2.remove();
                if(queue2.isEmpty()){
                    return data;
                }
                queue1.add(data);
            }
        }
        return -1;
    }

    public static int peek(){
        if(!queue1.isEmpty()){
            int data =-1;
            while (!queue1.isEmpty()) {
                data = queue1.remove();
                queue2.add(data);
            }
            return data;
        }else{

            int data =-1;
            while (!queue2.isEmpty()) {
                data = queue2.remove();
                if(queue2.isEmpty()){
                    return data;
                }
                queue1.add(data);
            }
            return  data;
        }
    }

    public static void print(){
        if(!queue1.isEmpty()){
            while (!queue1.isEmpty()) {
                System.out.println(queue1.remove());
            }
        }else{
            while (!queue2.isEmpty()) {
                System.out.println(queue2.remove());
            }
        }

        System.out.println("=======");
    }

    public static void main(String[] args) {
        add(1);
        add(2);
        add(3);
        add(4);
        remove();
        print();
    }
}
