class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int max=Integer.MIN_VALUE;
        for(int a:nums){
         
            max=Math.max(max,a);
        }
        int low=1,high=max;
        int ans=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(func(nums,threshold,mid)){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return ans;
        
    }
    public static boolean func(int [] arr,int t,int mid){
        int total=0;
        for(int a:arr){
            int x=(a/mid)+(a%mid==0?0:1);
            total+=x;
            if(total>t) return false;
        }
        return true;
    }
}