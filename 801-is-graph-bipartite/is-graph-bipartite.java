class Solution {
    public boolean isBipartite(int[][] graph) {
          List<List<Integer>> adj=new ArrayList<>();
        for(int [] arr:graph){
            List<Integer> list=new ArrayList<>();
            for(int n:arr){
                list.add(n);
            }
            adj.add(list);
        }
        int v=adj.size();
        int[] colored=new int[v];
        
        for(int i=0;i<v;i++){
            if(colored[i]==0){
                if(!dfs(adj,colored,i,v,2)) return false;
            }
        }
        return true;

    }
    private static boolean dfs(List<List<Integer>> adj,int[] colored,int i,int v,int color){
        colored[i]=color;
        for(int x:adj.get(i)){
            if(colored[x]==0){
             if(colored[i]==1){
                if(!dfs(adj,colored,x,v,2)) return false;
             }else if(colored[i]==2){
                if(!dfs(adj,colored,x,v,1)) return false;

             }
            }else if(colored[x]==colored[i]){
                return false;
            }
        }
        return true;
        
    }

}