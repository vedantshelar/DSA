import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.Comparator;

class ActivitySelection{

    public static int maximumActivitySelection(int[] start,int[] end){

        List<String> list = new ArrayList<>();
        int activities[][] = new int[start.length][3];

        for(int i=0;i<start.length;i++){
            activities[i][0] = i;
            activities[i][1] = start[i];
            activities[i][2] = end[i];
        }

        // sorting based on end time of activites 
        Arrays.sort(activities,Comparator.comparingDouble(o->o[2]));

        int startActivityTime = activities[0][1];
        int endActivityTime = activities[0][2];
        list.add("A"+activities[0][0]);

        for(int i=1;i<activities.length;i++){
            int currActivityStartTime = activities[i][1];
            
            if(currActivityStartTime>=endActivityTime){
                list.add("A"+activities[i][0]);
                endActivityTime = activities[i][2];
            }
        }

        System.out.println(list);
        return  list.size();
    }
    public static void main(String args[]){
        int start[] = {0,1,3,5,5,8};
        int end[] = {6,2,4,7,9,9};

        System.out.println(maximumActivitySelection(start, end));
    }
}