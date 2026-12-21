class Solution {
    public static int  first(int[] nums,int target){
        int n=nums.length;
        int low=0,high=n-1;
        int ans=-1;
        while(low<=high){
            int mid=low+((high-low)/2);
            if(nums[mid]==target){
                ans=mid;
                high=mid-1;
            }else if(nums[mid]<target){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return ans;

    }
    public static int  last(int[] nums,int target){
        int n=nums.length;
        int low=0,high=n-1;
        int ans=-1;
        while(low<=high){
            int mid=low+((high-low)/2);
            if(nums[mid]==target){
                ans=mid;
                low=mid+1;
            }else if(nums[mid]<target){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return ans;

    }
        
    
    public int[] searchRange(int[] nums, int target) {
        int ans[]=new int[2];
        ans[0]=first(nums,target);
        ans[1]=last(nums,target);
        return  ans;
    }
       
}