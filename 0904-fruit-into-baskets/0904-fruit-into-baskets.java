class Solution {
    public int totalFruit(int[] nums) {
        int n=nums.length;
        int l=0,r=0,ans=0;
        Map<Integer,Integer> map=new HashMap();
        for(r=0;r<n;r++){
            int x=nums[r];
            map.put(x,map.getOrDefault(x,0)+1);
            while(map.size()>2){
                map.put(nums[l],map.get(nums[l])-1);
                if(map.get(nums[l])==0) map.remove(nums[l]);
                l++;
            }
            int len=r-l+1;
            ans=Math.max(len,ans);
        }
        return ans;

        
    }
}