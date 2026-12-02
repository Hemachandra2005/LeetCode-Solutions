class Solution {
    public int islandPerimeter(int[][] grid) {
        int row=grid.length;
        int col=grid[0].length;
        int island=0;
        int neig=0;
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(grid[i][j]==1){
                    island++;
                    if(i>0 && grid[i-1][j]==1) neig++;
                    //if( i<row-1 && grid[i+1][j]==1) neig++;
                    if(j>0 && grid[i][j-1]==1) neig++;
                    //if(j<col-1 && grid[i][j+1]==1) neig++;
                }
            }
        }

        return (island*4)-(neig*2);


        
    }
}