import java.util.*;

public class FractionalKnapsack {

    public static double fractionalKnapsack(int value[],int weight[],int capacity){

        List<String> list = new ArrayList<>();
        double products[][] = new double[value.length][4];

        for(int i=0;i<products.length;i++){
            double currRatio = (double) value[i] / weight[i];
            products[i][0] = i;
            products[i][1] = value[i];
            products[i][2] = weight[i];
            products[i][3] = currRatio;
        }

        Arrays.sort(products,Comparator.comparingDouble(o->o[3]));

        double totalProfit = 0;

        for(int i=products.length-1;i>=0;i--){
            if(products[i][2]<=capacity){
                totalProfit += products[i][1];
                capacity = capacity- (int)products[i][2];
                list.add("P"+(int)products[i][0]);
            }else{
                double fractionOfProfit = (((double)capacity / products[i][2]) * products[i][1]);
                totalProfit += fractionOfProfit;
                list.add("P"+(int)products[i][0]);
                capacity = 0;
                break;
            }
        }

        System.out.println(list);
        return totalProfit;

    }

    public static void main(String args[]){
        int value[] = {60,100,120};
        int weight[] = {10,20,30};
        int capacity = 50;

        System.out.println(fractionalKnapsack(value, weight, capacity));
    }
}
