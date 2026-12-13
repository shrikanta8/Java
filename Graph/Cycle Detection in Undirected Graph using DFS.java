class Solution {
    boolean isCycleHelper(ArrayList<ArrayList<Integer>> adj, int node, int par, boolean[] visited){
         visited[node] = true;
         
         for(int nei:adj.get(node)){
             if(!visited[nei]){
                if(isCycleHelper(adj,nei,node,visited) ){
                    return true;
                }
             }else if(nei!=par){
                return true; 
             }
         }
        return false;
    }
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int n = adj.size();
        boolean[] visited = new boolean[n];
        
        for(int i=0;i<n;i++){
            if(!visited[i]){
                if(isCycleHelper(adj,i,-1,visited)){
                    return true;
                }
            }
        }
        return false;
        
    }
}
