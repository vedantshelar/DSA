import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class JobSequencing {

    public static void maximizeTheTotalProfit(int jobsInfo[][]){
        List<Integer> list = new ArrayList<>();
        Arrays.sort(jobsInfo,Comparator.comparingDouble(o->o[2]));

        int currTime = 0;

        for(int i=jobsInfo.length-1;i>=0;i--){
            if(currTime<jobsInfo[i][1]){
                currTime++;
                list.add(jobsInfo[i][0]);
            }
        }

        System.out.println(list);
    }
    public static void main(String[] args) {
        int jobsInfo[][] = {
            {0,4,20},
            {1,1,10},
            {2,1,40},
            {3,1,30}
        };

        maximizeTheTotalProfit(jobsInfo);

    }
}
