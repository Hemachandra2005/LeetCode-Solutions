class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m=mat.length;
        int n=mat[0].length;
        boolean[][] visited=new boolean[m][n];
        int[][] ans=new int[m][n];
        Queue<int []> queue = new ArrayDeque<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(mat[i][j] ==0){
                    queue.add(new int[]{i,j,0});
                    visited[i][j]=true;
                }
            }
        }  
        while(!queue.isEmpty()){
            int [] poll=queue.poll();
            int row=poll[0];
            int col=poll[1];
            int dist=poll[2];
            ans[row][col]=dist;
            if(row -1 >=0 && row-1<m && visited[row-1][col]==false){
                visited[row-1][col]=true;
                queue.add(new int[]{row-1,col,dist+1});
            }
            if(row +1 >=0 && row+1<m && visited[row+1][col]==false){
                visited[row+1][col]=true;
                queue.add(new int[]{row+1,col,dist+1});
            }
            if(col -1 >=0 && col-1<n && visited[row][col-1]==false){
                visited[row][col-1]=true;
                queue.add(new int[]{row,col-1,dist+1});
            }
            if(col+1 >=0 && col+1<n && visited[row][col+1]==false){
                visited[row][col+1]=true;
                queue.add(new int[]{row,col+1,dist+1}); 
            }

        }
        return ans;
    }
}