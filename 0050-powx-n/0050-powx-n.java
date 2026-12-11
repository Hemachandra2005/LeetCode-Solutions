class Solution {
    public double myPow(double x, int n) {
         if(n<0){
            long jn=n;
            return 1.0/he(x,-jn);
        }
        long jn=n;
        return he(x,jn);
    }

     public double he(double x, long n) {
       
        if(n==0){
            return 1.0;
        }
        if(n%2==0){    
            return he(x*x,n/2);
            
        }else{
            double ans=x*(he(x,n-1));
            return ans;
            
        }
       
    }
   
   
}