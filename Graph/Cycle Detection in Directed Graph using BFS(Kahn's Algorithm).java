class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int[] inDegree = new int[numCourses];
        Queue<Integer> qu = new LinkedList<>();
        int count = 0;

        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }

        for(int[] courses:prerequisites){
            int u = courses[1];
            int v = courses[0];
            adj.get(u).add(v);
            inDegree[v]++;
        }

        for(int i=0;i<numCourses;i++){
            if(inDegree[i]==0){
                qu.add(i);
                count++;
            }
        }

        while(!qu.isEmpty()){
            int node = qu.poll();

            for(int nei: adj.get(node)){
                --inDegree[nei];
                if(inDegree[nei] == 0){
                    count++;
                    qu.offer(nei);
                }
            }
        }

        return count == numCourses?true:false;
    }
}
