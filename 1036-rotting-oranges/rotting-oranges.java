class Solution {
    public int orangesRotting(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        Queue<int[]> queue=new ArrayDeque<>();
        boolean[][] visited=new boolean[m][n];
        int fresh=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2){
                    queue.add(new int[]{i,j,0});
                }else if(grid[i][j]==1){
                    fresh++;
                }
            }
        }
        int maxtime=0;
        while(!queue.isEmpty()){
            int [] poll=queue.poll();
            int row=poll[0];
            int col=poll[1];
            int time=poll[2];
            maxtime=Math.max(time,maxtime);
            
            
            if(row-1 >=0 && col<n && row-1 <m && col>=0 && grid[row-1][col]==1 && visited[row-1][col]==false){
                visited[row-1][col]=true;
                queue.add(new int[]{row-1,col,time+1});
                fresh--;
            }

            if(row+1 >=0 && col<n && row+1 <m && col>=0&& grid[row+1][col]==1 && visited[row+1][col]==false){
                visited[row+1][col]=true;
                queue.add(new int[]{row+1,col,time+1});
                fresh--;
            }

            if(row >=0 && row<m && col-1>=0 && col-1 <n&& grid[row][col-1]==1 && visited[row][col-1]==false){
                visited[row][col-1]=true;
                queue.add(new int[]{row,col-1,time+1});
                fresh--;
            }

            if(row >=0 && row<m && col+1>=0 && col+1 <n && grid[row][col+1]==1 && visited[row][col+1]==false){
                visited[row][col+1]=true;
                queue.add(new int[]{row,col+1,time+1});
                fresh--;
            }


            
           
        }
       if(fresh==0) return maxtime;
       else return -1;
        
    }
}