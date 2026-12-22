class Solution {
    
    public int minEatingSpeed(int[] piles, int h) {
        int max=Integer.MIN_VALUE;
        for(int a:piles){
            max=Math.max(max,a);
        }
        int low=1,high=max;
        int ans=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            boolean x=total(piles,mid,h);
            if(x){
               ans=mid;
               high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return ans;
    }
    public boolean total(int [] arr,int x,int h){
       int total=0;
      
       for(int a:arr){
         total+=(a/x)+(a%x==0?0:1);
         if(total>h) return false;
       }
       return true;
    }
}