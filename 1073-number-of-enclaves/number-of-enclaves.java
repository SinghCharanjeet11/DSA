class Pair{
    int row;
    int col;
    Pair(int row, int col){
        this.row= row;
        this.col= col;
    }
}
class Solution {
    private static void bfs(int[][] grid, boolean[][] vis, int row, int col){
        int m= grid.length;
        int n= grid[0].length;

        Queue<Pair>q= new LinkedList<>();
        q.offer(new Pair(row, col));
        vis[row][col]= true;
        int[] dr= {-1,0, 0, 1};
        int[] dc= {0,1,-1,0};


        while(!q.isEmpty()){
            Pair curr= q.poll();
            int r= curr.row;
            int c= curr.col;

            for(int i=0; i<4; i++){
                int nr= r+dr[i];
                int nc= c+dc[i];
                if(nr>=0 && nr<m && nc>=0 && nc<n && grid[nr][nc]==1 && !vis[nr][nc]){
                    vis[nr][nc]=true;
                    q.offer(new Pair(nr, nc));
                }
            }
        }


    }
    public int numEnclaves(int[][] grid) {
        int m= grid.length;
        int n= grid[0].length;

        boolean[][] vis= new boolean[m][n];
        
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(i==0 || i==m-1 || j==0 || j==n-1){
                    if(grid[i][j]==1 && !vis[i][j]){
                        bfs(grid, vis, i, j);
                    }
                }
            }
        }
        int count=0;
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j]==1 && !vis[i][j]){
                    count++;
                }
            }
        }
        return count;
        
    }
}