class Solution {
    public boolean buddyStrings(String s, String goal) {
        int ls=s.length();
        int gs=goal.length();
        if(ls != gs) return false;

        if(s.equals(goal)){
            Set<Character> set=new HashSet<>();
            for(char c:s.toCharArray()){
                if(!set.add(c)) return true;
            }
            return false;
        }

        List<Integer> list=new ArrayList<>();
        for(int i=0;i<ls;i++){
            if(s.charAt(i) !=goal.charAt(i)){
                list.add(i);
            }
        }

        if(list.size() !=2) return false;
        int i=list.get(0);
        int j=list.get(1);

        return (s.charAt(i)==goal.charAt(j) && s.charAt(j)==goal.charAt(i));


        
    }
}