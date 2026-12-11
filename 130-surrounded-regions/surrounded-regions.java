class Pair{
    int row;
    int col;
    Pair(int row, int col){
        this.row= row;
        this.col= col;
    }
}
class Solution {
    private static void bfs(char[][] board, boolean[][] vis, int row, int col){
        int m= board.length;
        int n= board[0].length;
        Queue<Pair> q= new LinkedList<>();
        q.offer(new Pair(row, col));
        vis[row][col]= true;
        int[] dr= {-1, 0, 0, 1};
        int[] dc= {0,-1, 1, 0};
        while(!q.isEmpty()){
            Pair curr=q.poll();
            int r= curr.row;
            int c= curr.col;

            for(int i=0; i<4; i++){
                int nr= r + dr[i];
                int nc= c + dc[i];
                if(nr>=0 && nr<m && nc>=0 && nc<n && !vis[nr][nc] && board[nr][nc]=='O'){
                    q.offer(new Pair(nr, nc));
                    vis[nr][nc]=true;
                }
            }

        }
    }
    public void solve(char[][] board) {
        int m= board.length;
        int n= board[0].length;
        boolean[][] vis= new boolean[m][n];
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(i==0 || j==0 || i==m-1 || j== n-1){
                    if(board[i][j]=='O' && !vis[i][j]){
                        bfs(board, vis, i, j);
                    }
                }
            }
        }
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(board[i][j]=='O' && !vis[i][j]){
                    board[i][j]='X';
                }
            }
        }
    }
}