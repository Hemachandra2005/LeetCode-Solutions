class Solution {
    public void solve(char[][] board) {
        int m=board.length;
        int n=board[0].length;
        char ans[][]=new char[m][n];
        boolean[][] visited=new boolean[m][n];
        for(int i=0;i<m;i++){
            if(board[i][0]=='O' && !visited[i][0]){
                dfs(ans,i,0,m,n,visited,board);

            }
        }
        for(int i=0;i<n;i++){
            if(board[0][i]=='O' && !visited[0][i]){
                dfs(ans,0,i,m,n,visited,board);

            }
        }
        for(int i=0;i<m;i++){
            if(board[i][n-1] =='O' && !visited[i][n-1]){
                dfs(ans,i,n-1,m,n,visited,board);

            }
        }
        for(int i=0;i<n;i++){
            if(board[m-1][i]=='O' && !visited[m-1][i]){
                dfs(ans,m-1,i,m,n,visited,board);

            }
        }

        for(int i=0;i<=m-1;i++){
            for(int j=0;j<=n-1;j++){
              if (!visited[i][j]) ans[i][j] = 'X';
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                board[i][j]=ans[i][j];
            }
        }

    




        
    }
    private static void dfs(char [][] ans,int m,int n,int i,int j,boolean[][] visited,char[][] board){
        visited[m][n]=true;
        ans[m][n]='O';
        if(m-1>=0 && board[m-1][n]=='O' && !visited[m-1][n]) dfs(ans,m-1,n,i,j,visited,board);
        if(m+1<i && board[m+1][n]=='O'&& !visited[m+1][n] ) dfs(ans,m+1,n,i,j,visited,board);
        if(n-1>=0 && board[m][n-1]=='O'&& !visited[m][n-1]) dfs(ans,m,n-1,i,j,visited,board);
        if(n+1<j && board[m][n+1]=='O'&& !visited[m][n+1]) dfs(ans,m,n+1,i,j,visited,board);
  
  
 
    }
}