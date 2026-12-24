class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        int m=isConnected[0].length;
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
            for(int j=0;j<m;j++){
                if(isConnected[i][j]==1) adj.get(i).add(j);
            }
        }
        int ans=dfs(adj);
        return ans;

        
    }
    private static int dfs(List<List<Integer>> adj){
        int v=adj.size();
        boolean[] visited=new boolean[v+1];
        List<Integer> result=new ArrayList<>();
        int ans=0;
        for(int i=0;i<v;i++){

            if(!visited[i]){
                ans++;
                dfshelper(i,adj,result,visited);
            }
        }
        return ans;
    }
    private static void dfshelper(int node,List<List<Integer>> adj,List<Integer> result,boolean [] visited ){
        if(!visited[node]){
            visited[node]=true;
            result.add(node);
            for(int x:adj.get(node)){
                dfshelper(x,adj,result,visited);
            }
        }

    }
}