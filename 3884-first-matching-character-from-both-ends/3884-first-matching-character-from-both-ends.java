class Solution {
    public int firstMatchingIndex(String s) {
        int l=s.length();
        for(int i=0;i<l;i++){
            if(s.charAt(i)== s.charAt(l-i-1)) return i;

        }

        return -1;
        
    }
}