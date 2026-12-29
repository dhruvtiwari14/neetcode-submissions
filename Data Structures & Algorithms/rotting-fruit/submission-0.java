class Pair {
    int row, col, tm;
    Pair(int row, int col, int tm) {
        this.row = row;
        this.col = col;
        this.tm = tm;//time
    }
}

class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] vis = new int[n][m];
        Queue<Pair> q = new LinkedList<>();
        int cntfresh=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==2){
                    q.add(new Pair(i,j,0));//first pe time 0 rehta na
                    vis[i][j]=2;
                }
                else vis[i][j]=0;

                if(grid[i][j]==1) cntfresh++;
            }
        }
        int ans=0;
        int cnt=0;
        int[] drow = {-1,0,1,0};//neighbours ke liye
        int[] dcol = {0,1,0,-1};

        while(!q.isEmpty()){
            int r = q.peek().row;//rotten wale ka row
            int c = q.peek().col;
            int t = q.peek().tm;
            q.poll();
            ans=Math.max(ans,t);

            for(int i=0;i<4;i++){//go to its neighbours
                int nrow = r + drow[i];//neigbouring row
                int ncol = c + dcol[i];//neigbouring col
                
                if(nrow>=0 && nrow<n && ncol>=0 && ncol<m &&
                    vis[nrow][ncol]!=2 && grid[nrow][ncol]==1){
                        vis[nrow][ncol]=2;
                        q.add(new Pair(nrow,ncol,t+1));
                        cnt++;                     
                }

            }
        }
        if(cnt!=cntfresh) return -1;
        return ans;

    }
}
