class Solution {
    public int longestOnes(int[] nums, int k) {
        int n=nums.length;
        int l=0,r=0,zero=0,ans=0;
        for(r=0;r<n;r++){
            if(nums[r]==0) zero++;
            while(zero>k){
                if(nums[l]==0) zero--;
                l++;
            }
            int len=r-l+1;
            ans=Math.max(ans,len);
        
        }
        return ans;
    }
}