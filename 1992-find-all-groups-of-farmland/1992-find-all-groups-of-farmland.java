class Pair {
    int r, c;
    Pair(int r, int c) {
        this.r = r;
        this.c = c;
    }
}
class Solution {
    public int[][] findFarmland(int[][] land) {
        int n=land.length;
        int m=land[0].length;
        Queue<Pair> q=new LinkedList<>();
        List<int[]> ans = new ArrayList<>();
        int[][] vis = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (land[i][j] == 1 && vis[i][j] == 0) {

                    int[] result = bfs(i, j, land, vis);
                    ans.add(result);
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }

    private int[] bfs(int row, int col,int[][] land,int[][] vis){
        int n = land.length;
        int m = land[0].length;
        Queue<Pair> q=new LinkedList<>();
        q.add(new Pair(row,col));
        int maxRow = row;
        int maxCol = col;
        vis[row][col]=1;
        int[] drow={-1,0,1,0};
        int[] dcol={0,1,0,-1};
        while(!q.isEmpty()){
            Pair p = q.poll();
            int r = p.r;
            int c = p.c;

            maxRow = Math.max(maxRow, r);
            maxCol = Math.max(maxCol, c);
            for(int i=0;i<4;i++){
                int nrow = r + drow[i];
                int ncol = c + dcol[i];
                if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && land[nrow][ncol]==1 && vis[nrow][ncol]==0){
                    q.add(new Pair(nrow,ncol));
                    vis[nrow][ncol]=1;
                }
            }
        }
        return new int[]{row, col, maxRow, maxCol};
    }
}