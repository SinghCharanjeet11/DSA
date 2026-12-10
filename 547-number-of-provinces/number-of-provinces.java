class Edge{
    int src;
    int dest;
    Edge(int src, int dest){
        this.src= src;
        this.dest= dest;
    }
}
class Solution {
    private static void bfs(int src, ArrayList<Edge>[] graph, boolean[] vis){
        Queue<Integer> q= new LinkedList<>();
        q.offer(src);
        vis[src]= true;
        while(!q.isEmpty()){
            int curr= q.poll();
            for(Edge e: graph[curr]){
                if(!vis[e.dest]){
                    vis[e.dest]= true;
                    q.offer(e.dest);
                }
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n= isConnected.length;
        ArrayList<Edge>[] graph= new ArrayList[n];

        for(int i=0; i<n; i++){
            graph[i]= new ArrayList<>();
        }

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(isConnected[i][j]==1 && i!=j){
                    graph[i].add(new Edge(i, j));
                }
            }
        }
        boolean[] vis= new boolean[n];
        int count=0;
        for(int i=0; i<n; i++){
            if(!vis[i]){
                bfs(i, graph, vis);
                count++;
            }
        }
        return count;

    }
}