import java.util.Stack;

public class ValidParenthesis {

    public static boolean validparenthesis(String s){
        Stack<Character> stack = new Stack<>();

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);

            if(ch=='(' || ch=='{' || ch=='['){
                stack.push(ch);
            }else{
                if(stack.isEmpty()){
                    return false;
                }
                char topChar = stack.peek();
                if(topChar=='[' && ch==']'){
                    stack.pop();
                }else if(topChar=='{' && ch=='}'){
                    stack.pop();
                }else if(topChar=='(' && ch==')'){
                    stack.pop();
                }else{
                    return  false;
                }
            }
        }

        return stack.isEmpty();
    }
    public static void main(String[] args) {
        System.out.println(validparenthesis("({[]}()[])"));
    }
}
