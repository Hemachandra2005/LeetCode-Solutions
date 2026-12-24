class Solution {
    public int findDuplicate(int[] nums) {
        int n=nums.length;
        int low=1,high=n-1;
        int ans=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            int count=0;
            for(int x:nums){
                if(x<=mid) count++;
            }
            if(count>mid){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return ans;
    }
}