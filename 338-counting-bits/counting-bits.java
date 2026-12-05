class Solution {
    public int[] countBits(int n) {
        int[] dp=new int[n+1];
        dp[0]=0;
        if (n==0) return dp;
        dp[1]=1;
        if (n==1) return dp;
        dp[2]=1;
        if (n==2) return dp;
        dp[3]=2;
        if (n==3) return dp;
        int h=2;
        for(int i=4;i<=n;i++){

            if(i==h*2){
              h=h*2;
            }
            dp[i]=dp[i-h]+1;
            
        }
        return dp;

        
    }
}