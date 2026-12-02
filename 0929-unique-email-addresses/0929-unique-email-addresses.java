class Solution {
    public int numUniqueEmails(String[] emails) {
        HashSet set=new HashSet<>();
        for(String email:emails){
            int i=email.indexOf('@');
            String local=email.substring(0,i);
            String domain=email.substring(i);
            if(local.contains("+")){
                int j=local.indexOf('+');
                local=local.substring(0,j);
            }
            local=local.replace(".","");
            String ans=local+domain;
            set.add(ans);
        }

        return set.size();
        
    }
}