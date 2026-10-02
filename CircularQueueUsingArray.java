public class CircularQueueUsingArray {

    public static int arr[] = new int[5];
    public static int n = arr.length;
    public static int front = -1;
    public static int rear = -1;

    public static void add(int data){
        if(front==-1 && rear==-1){
            front = (front+1)%n;
            rear = (rear+1)%n;
            arr[rear]=data;
        }else{
            if(((rear+1)%n)==front){
                System.out.println("Queue is full");
                return ;
            }
            rear = (rear+1)%n;
            arr[rear] = data;
        }
    }

    public static int remove(){
        if(front==-1 && rear==-1){
            return -1;
        }
        if(front==rear){
            int data = arr[front];
            front = rear =-1;
            return data;
        }
        int data = arr[front];
        front = (front+1)%n;
        return data;
    }

    public static int peek(){
        if(front==-1 && rear==-1){
            return -1;
        }
        return arr[front];
    }

    public static boolean isEmpty(){
        if(front==-1 && rear==-1){
            return  true;
        }else{
            return  false;
        }
    }

    public static void print(){
        if(isEmpty()){
            System.out.println("Queue is Empty!");
            return ;
        }

        int i = front;

        while (i!=rear) {
            System.out.println(arr[i]);
            i = (i+1)%n;
        }
        System.out.println(arr[rear]);
        System.out.println("========");
    }
   
    public static void main(String[] args) {
        add(1);
        add(2);
        add(3);
        add(4);
        add(5);
        remove();
        add(6);
        print();

    }
}
