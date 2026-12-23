class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n=matrix[0].length;
        int m=matrix.length;

        int row=0,colum=n-1;
       
        while(row<m && colum>=0){
            
            if(matrix[row][colum]==target){
                return true;
            }else if(matrix[row][colum]>target){
                colum--;
            }else{
                row++;
            }

        }
        return false;
    }
}