import java.util.Stack;

public class SimplifyPath {

    public static String simplifyPath(String path) {

        String expressions[] = path.split("/");
        Stack<String> stack = new Stack<>();

        for(int i=0;i<expressions.length;i++){
            String currExpression = expressions[i];

           if(currExpression.equals(".") || currExpression.equals("")){
            continue;
           }else if(currExpression.equals("..")){
            if(!stack.isEmpty()){
                stack.pop();
            }
           }else{
            stack.push(currExpression);
           }
        }


        if(stack.isEmpty()){
            return  "/";
        }else{
            String resultPath = "";

            while (!stack.isEmpty()) {
                resultPath = "/"+stack.peek()+resultPath;
                stack.pop();
            }

            return resultPath;
        }

    }
    public static void main(String[] args) {
        String path = "/home/user/document/../pircuture";
        System.out.println(simplifyPath(path));
    }
}
