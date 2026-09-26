import java.util.Stack;

public class MaxAreaInHistogram {

    public static int findMaxAreaInHistogram(int heights[]){

        Stack<Integer> stack = new Stack<>();
        int n = heights.length;
        int left[] = new int[n];
        int right[] = new int[n];

        //building left array
        for(int i=0;i<n;i++){
            int currNum = heights[i];

            while (!stack.isEmpty() && heights[stack.peek()]>=currNum) {
                stack.pop();
            }

            if(stack.isEmpty()){
                left[i]=-1;
                stack.push(i);
            }else{
                left[i]=stack.peek();
                stack.push(i);
            }
        }

        stack = new Stack<>();

        //right

        for(int i=n-1;i>=0;i--){

            int currNum = heights[i];

            while (!stack.isEmpty() && heights[stack.peek()]>=currNum) {
                stack.pop();
            }

            if(stack.isEmpty()){
                right[i]=n;
                stack.push(i);
            }else{
                right[i] = stack.peek();
                stack.push(i);
            }
        }

        // fiding max area

        int maxArea = Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            int height = heights[i];
            int width = right[i] - left[i] -1;
            int area = height * width;
            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }
    public static void main(String[] args) {
        int heights[] = {2,1,5,6,2,3};
        int maxArea = findMaxAreaInHistogram(heights);
        System.out.println(maxArea);
    }
}
