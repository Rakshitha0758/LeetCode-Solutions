class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int V = numCourses;
        int[] indegree = new int[V];
        Queue<Integer> q = new LinkedList<>();
        //create an adjacency list
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<V; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] pair : prerequisites){
            int course = pair[0];
            int prerequisite = pair[1];
            adj.get(prerequisite).add(course);
        }
        //find the indegree
        for(int i=0; i<V; i++){
            for(int it : adj.get(i)){
                indegree[it]++;
            }
        }
        for(int i=0; i<V; i++){
            if(indegree[i] == 0){
                q.offer(i);
            }
        }
        int count = 0;
        while(!q.isEmpty()){
            int node = q.peek();
            q.remove();
            for(int i : adj.get(node)){
                indegree[i]--;
                if(indegree[i] == 0){
                    q.offer(i);
                }
            }
            count++;
        }
        if(count == V){
            return true;
        }else{
            return false;
        }
    }
}