class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int total=0,max=0;
        for(int x:weights){
            total+=x;
            max=Math.max(max,x);
        }
        int low=max,high=total;
        int ans=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(func(weights,days,mid)){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return ans;
        
    }
    public static boolean func(int [] nums,int days,int mid){
        int total=0;
        int dcount=1;
        for(int n:nums){
           
            if((total+n)<=mid){
                total+=n;
            }else{
                dcount++;
                total=n;
                if(dcount>days) return false;

            }
        }
        return true;

    }
}