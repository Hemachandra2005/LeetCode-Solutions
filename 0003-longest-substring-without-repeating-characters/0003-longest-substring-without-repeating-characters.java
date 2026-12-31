class Solution {
    public int lengthOfLongestSubstring(String s) {
        int freq[]=new int[256];
        int n=s.length();
        int l=0,r=0,ans=0;
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            freq[c]++;
            while(freq[c]>1){
                freq[s.charAt(l)]--;
                l++;
            }
            int len=r-l+1;
            ans=Math.max(len,ans);
            r++;
        }
        return ans;

        
    }
}