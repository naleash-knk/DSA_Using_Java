package DynamicProgramming.knapsack;

public class Knapsack {

    public static int knapsack(int[] weights, int[] profits, int m){

        int n = weights.length;

        int[][] v = new int[n+1][m+1];

        for(int i=1;i<=n;i++){
            for(int w=0;w<=m;w++){
                if(weights[i-1]<=w){
                    v[i][w]=Math.max(v[i-1][w],profits[i-1]+v[i-1][w-weights[i-1]]);
                }
                else{
                    v[i][w] = v[i-1][w];
                }
            }
        }

        return v[n][m];
    }





    public static void main(String[] args) {
        int[] weights = {2,3,4,5};
        int[] profits = {1,2,5,6};

        int capacity = 8;

        

        System.out.println(knapsack(weights,profits,capacity));
    }
    
}
