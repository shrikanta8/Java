//can be solved with dijakstra algorithm but having k / stops in increasing fashion=> use quesus for that=bfs sort 
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] distance = new int[n];
        Arrays.fill(distance,Integer.MAX_VALUE);
        distance[src] = 0;

        for(int count=0;count<=k;count++){      //k stops means k+1 runs
            int[] newDist = distance.clone();

            for(int[] flight:flights){
                int u = flight[0], v = flight[1];
                int dist = flight[2];

                if(distance[u] == Integer.MAX_VALUE ){
                    continue;
                }
                newDist[v] = Math.min(newDist[v],distance[u]+dist);
            }
            distance = newDist;
        }
        return distance[dst]==Integer.MAX_VALUE?-1:distance[dst];
    }
}
