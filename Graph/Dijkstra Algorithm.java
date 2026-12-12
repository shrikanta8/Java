class Solution {
    public ArrayList<Integer> dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                       int src) {
     
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(a[0],b[0]));
            
        pq.offer(new int[]{0,src});
        
        int n = adj.size();
        ArrayList<Integer> arr = new ArrayList<>();
        
        for(int i=0;i<n;i++){
            arr.add(Integer.MAX_VALUE);
        }
        arr.set(src,0);
        
        while(!pq.isEmpty()){
            int wei = pq.peek()[0];
            int node = pq.peek()[1];
            
            pq.poll();
            
            // if this weight we got from pq is greater than arr stored wei. then skip it
            if(wei > arr.get(node)){
                continue;
            }
            
            for(ArrayList<Integer> nei: adj.get(node)){
                int newNode = nei.get(0), weiNode = nei.get(1);
                if(arr.get(newNode) > weiNode + wei){
                    arr.set(newNode,weiNode + wei);
                    pq.offer(new int[]{arr.get(newNode),newNode});
                }
            }
        }
            
        return arr;
        
    }
}
