class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m=matrix.length;
        int n=matrix[0].length;
        int l=0,h=m-1;
        while(l<=h){
            int i=l+(h-l)/2;
            int az=matrix[i][0],bz=matrix[i][n-1];
            if(az<=target && target<=bz){
                int low=0,high=n-1;
             while(low<=high){
                int mid=low+(high-low)/2;
                if(matrix[i][mid]==target) return true;
                else if(matrix[i][mid]>target) high=mid-1;
                else low=mid+1;

             }
             return false;
             
            }else if(target>bz){
                l=i+1;
             }else{
                h=i-1;
             }
        
        }
        return false;
    }
}