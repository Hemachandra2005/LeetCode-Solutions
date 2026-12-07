class Solution {
    public int numSquares(int n) {
    
        int [] dp=new int[n+1];
        Arrays.fill(dp,Integer.MAX_VALUE);
        dp[0]=0;
        dp[1]=1;
        if(n==1) return 1;
        for(int i=1;i<=n;i++){
            int root=(int) Math.sqrt(i);
            if(root*root==i){
                dp[i]=1;
            }
        }
        for(int i=2;i<=n;i++){

            for(int j=i-1;j>=0;j--){

                if(dp[j]==1){
                    dp[i]=Math.min(dp[j]+dp[i-j],dp[i]);
                }
            }
        }
        return dp[n];
    }
}