class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        char ans=letters[0];
        for(char a:letters){
            if(a>target){
                return a;
            }
        }
        return ans;

        
    }
}