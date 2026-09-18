import java.util.ArrayList;
import java.util.Stack;

public class NextGreaterProblem {
    public static int[] findNextGreater(int arr[]){
        Stack<Integer> stack = new Stack<>();
        int[] list = new int[arr.length];
      
        for(int i=arr.length-1;i>=0;i--){
          while (!stack.isEmpty() && arr[stack.peek()]<=arr[i]) {
              stack.pop();
          }
          if(stack.isEmpty()){
            list[i]=-1;
            stack.push(i);
          }else{
            list[i] = arr[stack.peek()];
            stack.push(i);
          }
        }
        return list;
      }
        public static void main(String[] args) {
          int arr[] = {6,8,0,1,3};
          int list[] = findNextGreater(arr);
      
          for(int i=0;i<list.length;i++){
            System.out.print(list[i]+", ");
          }
        }
}
