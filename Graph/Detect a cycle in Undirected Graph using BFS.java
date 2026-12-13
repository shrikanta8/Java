// https://www.geeksforgeeks.org/problems/detect-cycle-in-an-undirected-graph/1

class Solution {
    boolean isCycleHelper(ArrayList<ArrayList<Integer>> adj, int node, boolean[] visited){
        Queue<int[]> qu = new LinkedList<>();
        
        qu.add(new int[]{node,-1});
        visited[node] = true;
        
        while(!qu.isEmpty()){
            int[] top = qu.poll();
            int ele = top[0];
            int par = top[1];
            
            for(int nei:adj.get(ele)){
                if(!visited[nei]){
                    visited[nei]=true;
                    qu.offer(new int[]{nei,ele});
                }
                else if(nei!=par){
                    return true;                    
                }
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
                if(isCycleHelper(adj,i,visited)){
                    return true;
                }
            }
        }
        return false;
        
    }
}
