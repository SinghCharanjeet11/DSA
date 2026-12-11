class Pair{
    int row;
    int col;
    int d;
    Pair(int row, int col, int d){
        this.row= row;
        this.col= col;
        this.d= d;
    }
}
class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m= mat.length;
        int n= mat[0].length;

        boolean[][] vis= new boolean[m][n];
        int[][] dist= new int[m][n];
        Queue<Pair> q= new LinkedList<>();
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(mat[i][j]==0){
                    q.offer(new Pair(i,j,0));
                    vis[i][j]=true;
                }
            }
        }
        
        int[] dr= {-1, 0, 0, 1};
        int[] dc= {0, -1, 1, 0};
        while(!q.isEmpty()){
            Pair curr= q.poll();
            int row= curr.row;
            int col= curr.col;
            int d=curr.d;
            dist[row][col]= d;

            for(int i=0; i<4; i++){
                int nr= row + dr[i];
                int nc= col + dc[i];

                if(nr>=0 && nr<m && nc>=0 && nc<n && !vis[nr][nc]){
                    vis[nr][nc]=true;
                    q.offer(new Pair(nr, nc, d+1));
                }
            }
        }
        return dist;
    }
}