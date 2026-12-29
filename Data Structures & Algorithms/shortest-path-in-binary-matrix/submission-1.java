class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n=grid.length;
        boolean[][] visit=new boolean[n][n];
        if(grid[0][0]==1 || grid[n-1][n-1]==1) return -1;

        Queue<int[]> q=new LinkedList<>();
        q.offer(new int[]{0,0,1});
        visit[0][0]=true;

        int[][] dirs={{0,1},{1,0},{-1,0},{0,-1},
                      {1,1},{-1,-1},{1,-1},{-1,1}};

        while(!q.isEmpty()){
            int[] curr=q.poll();
            int row=curr[0];
            int col=curr[1];
            int len=curr[2];

            if(row==n-1 && col==n-1) return len;

            for(int[] d:dirs){
                int nr=row+d[0];
                int nc=col+d[1];

                if(nr<n && nc<n && nr>=0 && nc>=0 && grid[nr][nc]==0 && !visit[nr][nc]){
                    q.offer(new int[]{nr,nc,len+1});
                    visit[nr][nc]=true;
                }
            }
        }
        return -1;
    }
}