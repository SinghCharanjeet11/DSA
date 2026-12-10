class Edge{
    int src;
    int dest;
    Edge(int src, int dest){
        this.src= src;
        this.dest= dest;
    }
}
class Solution {
    private static boolean bfs(ArrayList<Edge>[] graph, boolean[] vis, int src){
        Queue<Integer> q= new LinkedList<>();
        q.offer(src);
        vis[src]= true;
        int v=0;
        int deg=0;

        while(!q.isEmpty()){
            int curr= q.poll();
            v++;
            deg+= graph[curr].size();
            for(Edge e: graph[curr]){
                if(!vis[e.dest]){
                    vis[e.dest]= true;
                    q.offer(e.dest);
                }
            }
        }
        return deg == v * (v - 1);
    }
    public int countCompleteComponents(int n, int[][] edges) {
        ArrayList<Edge>[] graph= new ArrayList[n];

        for(int i=0; i<n; i++){
            graph[i]= new ArrayList<>();
        }

        for(int i=0; i<edges.length; i++){
            int u= edges[i][0];
            int v= edges[i][1];
            graph[u].add(new Edge(u,v));
            graph[v].add(new Edge(v, u));
        }

        boolean[] vis= new boolean[n];
        int count=0;
        for(int i=0; i<n; i++){
            if(!vis[i]){
                if(bfs(graph, vis, i)){
                    count++;
                }
            }
        }
        return count;
        


        
    }
}