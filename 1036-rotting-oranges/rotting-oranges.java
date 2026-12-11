class Pair{
    int row;
    int col;
    int time;
    Pair(int row, int col, int time){
        this.row= row;
        this.col= col;
        this.time= time;
    }
}
class Solution {
    public int orangesRotting(int[][] grid) {
        int m= grid.length;
        int n=grid[0].length;

        Queue<Pair> q= new LinkedList<>();
        int maxTime=0;
        int ones=0;
        for(int i=0; i<m;  i++){
            for(int j=0; j<n; j++){
                if(grid[i][j]==2){
                    q.offer(new Pair(i, j, 0));
                }
                else if(grid[i][j]==1){
                    ones++;
                }
            }
        }
        if(ones==0){
            return 0;
        }
        int[] dr= {-1, 0, 0, 1};
        int[] dc= { 0, -1, 1, 0};

        while(!q.isEmpty()){
            Pair curr= q.poll();
            int row= curr.row;
            int col= curr.col;
            int time= curr.time;
            maxTime= Math.max(maxTime, time);
            for(int i=0; i<4; i++){
                int nr= row+ dr[i];
                int nc= col + dc[i];
                if(nr>=0 && nc>=0 && nr<m && nc<n && grid[nr][nc]==1){
                    grid[nr][nc]=2;
                    ones--;
                    q.offer(new Pair(nr, nc, time+1));
                }
            }
        }
        if(ones>0){
            return -1;
        }
        return maxTime;
    }
}