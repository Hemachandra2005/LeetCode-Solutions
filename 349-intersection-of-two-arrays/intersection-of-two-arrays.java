class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set1=new HashSet<>();
        Set<Integer> set2=new HashSet<>();
        int n=nums1.length;

       
        for(int a:nums1){
            set1.add(a);
        }
         for(int a:nums2){
            set2.add(a);
        }
        Set<Integer> as=new HashSet<>();
        
        
        for(int a:set1){
            if(set2.contains(a)){
            as.add(a);
            }
        }
        int l=as.size();
        int [] ans=new int[l];
        int i=0;
        for(int a:as){
            ans[i]=a;
            i++;
        }
        return ans;

        
    }
}