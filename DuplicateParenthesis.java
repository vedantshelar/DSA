import java.util.Stack;

public class DuplicateParenthesis {

    public static boolean findDuplicateParenthesis(String expression){
        Stack<Character> stack = new Stack<>();

        for(int i=0;i<expression.length();i++){
            char currChar = expression.charAt(i);

            if(currChar!=')'){
                stack.push(currChar);
            }else{
                int count = 0;

                while (!stack.isEmpty() && stack.peek()!='(') {
                    stack.pop();
                    count++;
                }

                if(count==0){
                    return true;
                }else{
                    stack.pop();
                }
            }
        }

        if(stack.isEmpty()){
            return false;
        }else{
            return true;
        }
    }
    public static void main(String[] args) {
        String expression = "((a+b)+(c+d))";
        System.out.println(findDuplicateParenthesis(expression));
    }
}
