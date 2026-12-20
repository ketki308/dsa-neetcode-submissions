class Solution {
    public boolean exist(char[][] board, String word) {
        int m=board.length;
        int n=board[0].length;

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(dfs(board,word,i,j,0)){
                    return true;
                }
            }
        }
        return false;
    }
    private boolean dfs(char[][] board,String word,int r,int c,int ind){
        int m=board.length;
        int n=board[0].length;

        if(ind==word.length()) return true;

        if(r<0 || c<0 || r>=m || c>=n || board[r][c]!=word.charAt(ind)){
            return false;
        }

        char temp=board[r][c];
        board[r][c]='#';
        boolean found= dfs(board,word,r+1,c,ind+1) ||
                       dfs(board,word,r-1,c,ind+1) ||
                       dfs(board,word,r,c+1,ind+1) ||
                       dfs(board,word,r,c-1,ind+1);

        board[r][c]=temp;

        return found;
    }
}
