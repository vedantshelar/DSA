public class QueueUsingArray {

    public static int arr[] = new int[5];
    public static int front = -1;
    public  static int rear = -1;

    public static void add(int data){

        if(front==-1 && rear==-1){
            rear++;
            front++;
            arr[rear] = data;
        }else{
            rear++;
            if(rear==arr.length){
                System.out.println("Queue is full");
            }else{
                arr[rear] = data;
            }
        }
    }

    public static int remove(){
        if(front==-1 || (front > rear) || front==arr.length){
            System.out.println("Queue is empty!");
            return -1;
        }

        int data = arr[front];
        
        for(int i=1;i<=rear;i++){
            arr[i-1]=arr[i];
        }
        rear--;
        if(rear==-1){
            front=-1;
        }
        return data;
    }

    public static int peek(){
        if(front==-1 || (front > rear) || front==arr.length){
            System.out.println("Queue is empty!");
            return -1;
        }
        return arr[front];
    }

    public static void print(){
        if(front==-1 || (front > rear) || front==arr.length){
            System.out.println("Queue is empty");
            return ;
        }

        for(int i=0;i<=rear;i++){
            System.out.println("Queue data : ");
            System.out.println(arr[i]);
            System.out.println("========");
        }
    }
    public static void main(String[] args) {
        add(1);
        add(2);
        add(3);
        add(4);
        add(5);
        remove();
        remove();
        print();
    }
}
