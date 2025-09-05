package backtracking_recursion.DFS;

import java.util.Iterator;
import java.util.LinkedList;

public class DFS {
    private int vertices;
    private LinkedList<Integer> adjList[];

    @SuppressWarnings({ "unchecked", "rawtypes" })
    DFS(int v){
        this.vertices = v;
        adjList = new LinkedList[v];

        for(int i=0;i<v;i++){
            adjList[i]=new LinkedList();
        }
    }

    public  void addEdge(int v, int  w){
        adjList[v].add(w);
    }

    public void DFSTraversal(int v){
        boolean visited[] = new boolean[vertices];

        DFSUtil(v,visited);
    }

    public void DFSUtil(int v, boolean visited[]){
        visited[v]=true;
        System.out.println(v+" ");

        Iterator<Integer> i = adjList[v].listIterator();
        
        while(i.hasNext()){
            int n = i.next();

            if(!visited[n]){
                DFSUtil(n,visited);
            }
        }
    }

   

    public static void main(String args[]){
        DFS g = new DFS(4);

        g.addEdge(0,1);
        g.addEdge(0,2);
        g.addEdge(1,2);
        g.addEdge(2,0);
        g.addEdge(2,3);
        g.addEdge(3, 3);

        System.out.println("DFS Traversal: ");

        g.DFSTraversal(0);
    }
    
}
