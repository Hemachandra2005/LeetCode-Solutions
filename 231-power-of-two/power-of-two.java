class Solution {
    public boolean isPowerOfTwo(int a) {

        long n=(long) a;
        if(n==0)return false;
        if((n & n-1)==0){
            return true;
        }else{
            return false;
        }
    }
}