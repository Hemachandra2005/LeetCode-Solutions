class Solution {
    public int maxProduct(int[] nums) {
        int n=nums.length;
        long prefixsum=1;
        long suffixsum=1;
        long ans=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(prefixsum==0) prefixsum=1;
            if(suffixsum==0) suffixsum=1;

            prefixsum*=nums[i];
            suffixsum*=nums[n-1-i];

            ans=Math.max(ans,Math.max(prefixsum,suffixsum));


        }

        return (int)ans;
        
    }
}