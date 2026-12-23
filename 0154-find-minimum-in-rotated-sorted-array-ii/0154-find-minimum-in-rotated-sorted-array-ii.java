class Solution {
    public int findMin(int[] nums) {
        int n=nums.length;
        if(n==1) return nums[0];
        int low=0,high=n-1,min=Integer.MAX_VALUE;
        while(low<=high){
            int mid=low+(high-low)/2;
            min=Math.min(min,nums[mid]);
            if(nums[low]==nums[mid] && nums[mid]==nums[high]){
                high--;
                low++;
            }
            else if(nums[low]<=nums[mid]){
                min=Math.min(min,nums[low]);
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return min;
        
    }
}