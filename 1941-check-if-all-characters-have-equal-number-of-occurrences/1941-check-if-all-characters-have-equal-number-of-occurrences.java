class Solution {
    public boolean areOccurrencesEqual(String s) {
        Map<Character,Integer> map=new HashMap<>();
        for(char a :s.toCharArray()){
            map.put(a,map.getOrDefault(a,0)+1);
        }
        int a=map.get(s.charAt(0));

        for(int i:map.values()){
            if(i !=a) return false;
        }

        return true;
        
        
    }
}