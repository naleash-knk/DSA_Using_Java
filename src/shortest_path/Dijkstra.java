package shortest_path;
import java.util.*;

public class Dijkstra{
    public static int V = 6;
    public static int INF = Integer.MAX_VALUE;

    public static int minDist(int[] dist,boolean[] sptset){
        int min = INF, min_ind = -1;

        for(int i=0;i<V;i++){
            if(!sptset[i]&&dist[i]<min){
                min=dist[i];
                min_ind=i;
            }
        }

        return min_ind;
    }

    public static void printSolution(int dist[]){

        for(int i=0;i<V;i++){
            System.out.println(i+ "\t\t"+dist[i]);
        }
    }

    public static void dijkstra(int[][] graph,int src){
        int dist[] = new int[V];
        boolean sptset[] = new boolean[V];

        Arrays.fill(dist,INF);
        Arrays.fill(sptset,false);

        dist[src]=0;

        for(int count = 0;count<V-1;count++){
            int u = minDist(dist,sptset);

            sptset[u]=true;

            for(int v=0;v<V;v++){
                if(!sptset[v]&&graph[u][v]!=0&&dist[u]!=INF&&dist[u]+graph[u][v]<dist[v]){
                    dist[v]=dist[u]+graph[u][v];
                }
            }
        }
        System.out.println("Vertex \t Distance from Source "+src);
        printSolution(dist);
    }

    public static void main(String [] args){
        int graph[][] = {
            {0,2,4,0,0,0},
            {0,0,1,7,0,0},
            {0,0,0,0,3,0},
            {0,0,0,0,0,1},
            {0,0,0,2,0,5},
            {0,0,0,0,0,0}
        };

        dijkstra(graph,0);
    }
}