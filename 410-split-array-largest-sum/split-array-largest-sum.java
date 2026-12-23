class Solution {
    public int splitArray(int[] nums, int k) {
        int n=nums.length;
        int sum=0,min=Integer.MIN_VALUE;
        for(int j:nums){
            sum+=j;
            min=Math.max(min,j);
        }
        int low=min,high=sum,ans=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(can(nums,k,n,mid)){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return ans;


        
    }
    private static boolean can(int nums[],int k,int n,int mid){
        int count=1, last=nums[0];
        for(int i=1;i<n;i++){
            if(last+nums[i]<=mid){
                last+=nums[i];
            }else{
                count++;
                last=nums[i];
            }
            if(count>k) return false;

        }
     
        return true;

    }
}