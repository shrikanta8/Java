class Solution {
    public ArrayList<Integer> bellmanFord(int V, int[][] edges, int src) {
        // code here
        ArrayList<Integer> arr = new ArrayList<>(
            Collections.nCopies(V,(int)1e8)
        );
          
        arr.set(src,0);
        
        for(int i=0;i<V;i++){
            for(int[] edge:edges){
                
                int u = edge[0], v = edge[1];
                int wei = edge[2];
                
                if(arr.get(u) != (int)1e8 && arr.get(u)+wei<arr.get(v)){
                    
                    if(i==V-1){
                        return new ArrayList<>(Collections.singletonList(-1));
                    }
                    arr.set(v,wei+arr.get(u));
                }
            }
        }
        return arr;
        
    }
}
