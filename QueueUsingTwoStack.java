import java.util.Stack;

public class QueueUsingTwoStack {

public static Stack<Integer> stack1 = new Stack<>();    
public static Stack<Integer> stack2 = new Stack<>(); 

public static void add(int data){
    while (!stack1.isEmpty()) {
        stack2.push(stack1.pop());
    }

    if(stack1.isEmpty()){
        stack1.push(data);
        while (!stack2.isEmpty()) {
            stack1.push(stack2.pop());
        }
    }
}

public static int remove(){
    if (stack1.isEmpty()) {
        return -1;
    }

    return stack1.pop();
}

public static int peek(){
    if (stack1.isEmpty()) {
        return -1;
    }

    return stack1.peek();
}

public static void print(){
    System.out.println("=============");

    while (!stack1.isEmpty()) {
        System.out.println(stack1.pop());
    }

    System.out.println("=============");
}
    public static void main(String[] args) {
        add(1);
        add(2);
        add(3);
        add(4);
        remove();
        System.out.println(peek());
        print();
    }
}
