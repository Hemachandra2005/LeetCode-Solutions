class Solution {
    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        int max=0;
        for(int n:position){
            max=Math.max(n,max);
        }
        int low=1,high=max;
        while(low<=high){
            int mid=low+(high-low)/2;
            int ans=0;
            if(can(position,mid,m)){
                ans=mid;
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return low-1;
    }
    private static boolean can(int nums[],int mid,int m){
        int count=1,last=nums[0];
        int n=nums.length;
        for(int i=1;i<n;i++){
            if(nums[i]-last>=mid){
                count++;
                last=nums[i];
            }
            if(count>=m) return true;

        }
        return false;

    }
}