package DynamicProgramming.TSP;

import java.util.*;

public class TravellingShortestPath {

    private static final int INF = 1000000000;

    public static int tsp(int[][] graph){

        int n=graph.length;
        int[][] dp = new int[n][1<<n];

        for(int[] row:dp){
            Arrays.fill(row,INF);
        }

        dp[0][1] = 0;

        for(int mask = 1; mask<(1<<n);mask+=2){
            for(int u=0;u<n;u++){
                if((mask&(1<<u))!=0){
                    for(int v=0;v<n;v++){
                        if((mask&(1<<v))==0 && graph[u][v]!=INF){
                            int newMask = mask|(1<<v);

                            dp[v][newMask] = Math.min(dp[v][newMask],dp[u][mask]+graph[u][v]);

                        }
                    }
                }
            }
        }

        int minCost = INF;

        for(int u=1;u<n;u++){
            if(graph[u][0]!=INF){
                minCost = Math.min(minCost,dp[u][(1<<n)-1]+graph[u][0]);
            }
        }

        return minCost;
    }

    public static void main(String[] args) {

        int[][] graph = {
            {INF,10,15,20},
            {5,INF,9,10},
            {6,13,INF,12},
            {8,8,9,INF}
        };

        int minCost = tsp(graph);

        System.out.println(minCost);
        
    }
    
}
