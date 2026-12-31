class Solution {
    public int maxScore(int[] arr, int K) {
        int n=arr.length;
        int rightsum=0,leftsum=0,maxsum=0,l=0,r=n-1;
        for(int i=0;i<K;i++){
            leftsum+=arr[i];
        }
        maxsum=leftsum;
        for(int i=K-1;i>=0;i--){
            leftsum-=arr[i];
            rightsum+=arr[r];
            r--;
            maxsum=Math.max(maxsum,rightsum+leftsum);
        }

        return maxsum;
        
         
        
    }
    
}