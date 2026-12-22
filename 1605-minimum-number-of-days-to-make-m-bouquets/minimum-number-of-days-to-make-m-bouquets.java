class Solution {
    public int minDays(int[] bloomday, int m, int k) {
        int n=bloomday.length;
        if(m*k >n) return -1;
        int min=Integer.MAX_VALUE,max=Integer.MIN_VALUE;
        for(int a:bloomday){
             min=Math.min(min,a);
             max=Math.max(max,a);
        }
        int low=min,high=max;
        int ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            int a=bouquet(bloomday,mid,k);
            if(a>=m){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return ans;  
    }
    public static int bouquet(int [] arr,int mid,int k){
        int total=0,count=0;
        for(int a:arr){
            if(a<=mid){
              count++;
            }
            else{
                total+=(count/k);
                count=0;
            }
            
        }
        total+=(count/k);
        return total;

    }
}