class Solution {
    public boolean areAlmostEqual(String s1, String s2) {
        int sa=s1.length();
        int sb=s2.length();
        if(sa != sb) return false;

        if(s1.equals(s2)){
           return true;

        }
        List<Integer> list = new LinkedList<>();
        for(int i=0;i<sa;i++){
            
            if(s1.charAt(i) != s2.charAt(i)){
                list.add(i);
            }
            
        }
        if( list.size() !=2) return false;

            int ii=list.get(0);
            int j=list.get(1);

        return (s1.charAt(ii)==s2.charAt(j) && s1.charAt(j)==s2.charAt(ii));


        
    }
}