import java.util.Queue;
import java.util.LinkedList;;

public class FirstNonRepeating {

    public static char[] firstNonRepeating(String s){
        int n = s.length();
        char res[] = new char[n];
        int freqMap[] = new int[26];
        Queue<Character> queue = new LinkedList<>();

        for(int i=0;i<s.length();i++){
            char currChar = s.charAt(i);
            freqMap[currChar-'a']++;
            queue.add(currChar);

            while (!queue.isEmpty()) {
                char frontChar = queue.peek();
                if(freqMap[frontChar-'a']<=1){
                    res[i]=frontChar;
                    break;
                }
                queue.remove();
            }

            if(queue.isEmpty()){
                res[i] = '0';
            }
        }
        return res;

    }
    public static void main(String[] args) {
        String s = "aabccxb";
        char res[] = firstNonRepeating(s);
        for(int i=0;i<res.length;i++){
            System.out.print(res[i]+" ");
        }
    }
}
