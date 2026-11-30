import java.util.Arrays;
import java.util.Comparator;

public class ChocolaProblem {

    public static void minimumCostToCutTheCocolateIntoSquarePieces(int m,int n,Integer verticalCost[],Integer horizontalCost[]){
        int totalCost = 0;
        int verticalPieces = 1;
        int horizontalPieces = 1;
        int i=0;
        int j=0;

        Arrays.sort(verticalCost,Comparator.reverseOrder());
        Arrays.sort(horizontalCost,Comparator.reverseOrder());

        while (i<verticalCost.length && j<horizontalCost.length) {
            if(verticalCost[i]>horizontalCost[j]){
                totalCost += verticalCost[i] * horizontalPieces;
                verticalPieces++;
                i++;
            }else{
                totalCost += horizontalCost[j] * verticalPieces;
                horizontalPieces++;
                j++;
            }
        }

        while (i<verticalCost.length) {
            totalCost += verticalCost[i] * horizontalPieces;
            verticalPieces++;
            i++;
        }
        
        while (j<horizontalCost.length) {
            totalCost += horizontalCost[j] * verticalPieces;
            horizontalPieces++;
            j++;
        }

        System.out.println("Minimum Cost to Cut the Chocolate Into Squares is : "+totalCost);  
    }
    public static void main(String[] args) {
        int n = 4;
        int m = 6;

        Integer verticalCost[] = {2,1,3,1,4}; 
        Integer horizontalCost[] = {4,1,2};

        minimumCostToCutTheCocolateIntoSquarePieces(m, n, verticalCost, horizontalCost);

    }
}
