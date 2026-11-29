import java.util.Arrays;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;

public class IndianCoin {
    public static int minimumNumberOfNotesForChangeForValue(Integer notes[],int value){
        Arrays.sort(notes,Comparator.reverseOrder());
        List<Integer> list = new ArrayList<>();
        int count = 0;

        for(int i=0;i<notes.length;i++){
            if(notes[i]>value){
                continue;
            }else{
                while (notes[i]<=value) {
                    count++;
                    list.add(notes[i]);
                    value = value - notes[i];
                }
            }
            if(value<=0){
                break;
            }
        }
        System.out.println(list);
        return count;
    }
    public static void main(String[] args) {
        Integer notes[] = {1,2,5,10,20,50,100,500,2000};
        int value = 590;
        int count = minimumNumberOfNotesForChangeForValue(notes, value);
        System.out.println(count);
    }

}
