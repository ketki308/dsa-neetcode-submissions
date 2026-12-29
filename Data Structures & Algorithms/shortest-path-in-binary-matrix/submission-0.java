class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int count=0;
        int m=grid.length;
        int n=grid[0].length;
        Queue<int[]> q=new LinkedList<>();

        if(grid[0][0]!=0){
            return -1;
        }
        
        q.offer(new int[]{0,0});
        

        while(!q.isEmpty()){
            int size=q.size();

            for(int i=0;i<size;i++){
                int[] curr=q.poll();
                int row=curr[0];
                int col=curr[1];

                if(row<m && col<n && row>=0 && col>=0 && grid[row][col]==0){
                    q.offer(new int[]{row+1,col+1});
                    count++;
                }
            }
        }   

        return count;
    }
}