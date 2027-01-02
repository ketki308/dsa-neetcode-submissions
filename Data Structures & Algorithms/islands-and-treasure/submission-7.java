class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        Queue<int[]> q=new LinkedList<>();
        boolean[][] used=new boolean[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==0){
                    q.offer(new int[]{i,j});
                    used[i][j]=true;
                }
            }
        }
        
        int[][] dirs={{1,0},{0,1},{0,-1},{-1,0}};

        while(!q.isEmpty()){
            int size=q.size();
            for(int i=0;i<size;i++){
            int[] curr=q.poll();
            int r=curr[0];
            int c=curr[1];
            for(int[] d:dirs){
                int nr=r+d[0];
                int nc=c+d[1];

                if(nr<m && nc<n && nr>=0 && nc>=0 && grid[nr][nc]==Integer.MAX_VALUE){
                    grid[nr][nc]=grid[r][c]+1;
                    used[nr][nc]=true;
                    q.offer(new int[]{nr,nc});
                }
            }
        }
        }
        
    }
}
