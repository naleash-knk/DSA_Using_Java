package DynamicProgramming.multi_stage_graph;

import java.util.Arrays;

public class MultiStageGraph {

    static final int INF = Integer.MAX_VALUE;

    public static int shortestPath(int[][] graph,int stages){

        int n = graph.length;
        int[] cost = new int[n];
        int[] path = new int[n];

        Arrays.fill(cost,INF);

        cost[n-1] =0;

        for(int i=n-2;i>=0;i--){
            for(int j=i+1;j<n;j++){
                if(graph[i][j]!=INF && cost[i]>graph[i][j]+cost[j]){
                    cost[i]=graph[i][j]+cost[j];
                    path[i]=j;
                }
            }
        }

        int[] resPath = new int[stages];

        resPath[0]=0;

        for(int i=1;i<stages;i++){
            resPath[i]=path[resPath[i-1]];
        }
        System.out.println("Shortest Path: ");

        for(int i=0;i<stages;i++){
            System.out.print(resPath[i]+" ");
        }

        System.out.println();


        return cost[0];
    }

    public static void main(String[] args) {

        int[][] graph={
            {INF,9,7,3,2,INF,INF,INF,INF,INF,INF,INF},
            {INF,INF,INF,INF,INF,4,2,INF,INF,INF,INF,INF},
            {INF,INF,INF,INF,INF,2,7,INF,INF,INF,INF,INF},
            {INF,INF,INF,INF,INF,INF,INF,11,INF,INF,INF,INF},
            {INF,INF,INF,INF,INF,INF,11,8,INF,INF,INF,INF},
            {INF,INF,INF,INF,INF,INF,INF,INF,6,5,INF,INF},
            {INF,INF,INF,INF,INF,INF,INF,INF,4,3,INF,INF},
            {INF,INF,INF,INF,INF,INF,INF,INF,INF,5,6,INF},
            {INF,INF,INF,INF,INF,INF,INF,INF,INF,INF,INF,4},
            {INF,INF,INF,INF,INF,INF,INF,INF,INF,INF,INF,2},
            {INF,INF,INF,INF,INF,INF,INF,INF,INF,INF,INF,5},
            {INF,INF,INF,INF,INF,INF,INF,INF,INF,INF,INF,INF},
        };

        System.out.println(graph.length);
        
        int stages = 5;

        int minCost = shortestPath(graph,stages);
        System.out.println("Minimum Cost: "+minCost);
    }
    
}
