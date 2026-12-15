class Pair {
    int row;
    int col;
    Pair(int row, int col) {
        this.row = row;
        this.col = col;
    }
}
class Solution {
    private static int[] bfs(int[][] land, boolean[][] vis, int row, int col) {
        int m = land.length;
        int n = land[0].length;
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(row, col));
        vis[row][col] = true;

        int maxRow = row;
        int maxCol = col;

        int[] dr = {-1, 0, 0, 1};
        int[] dc = {0, -1, 1, 0};
        while (!q.isEmpty()) {
            Pair curr = q.poll();
            int r = curr.row;
            int c = curr.col;
            maxRow = Math.max(maxRow, r);
            maxCol = Math.max(maxCol, c);

            for(int i = 0; i < 4; i++){
                int nr = r + dr[i];
                int nc = c + dc[i];
                if(nr >= 0 && nr < m && nc >= 0 && nc < n && !vis[nr][nc] && land[nr][nc] == 1) {
                    vis[nr][nc] = true;
                    q.offer(new Pair(nr, nc));
                }
            }
        }
        return new int[]{row, col, maxRow, maxCol};
    }
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        boolean[][] vis = new boolean[m][n];
        ArrayList<int[]> ans = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(land[i][j] == 1 && !vis[i][j]) {
                    ans.add(bfs(land, vis, i, j));
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}