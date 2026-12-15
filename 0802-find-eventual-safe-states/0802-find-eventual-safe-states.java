//BFS SOLUTION USING REVERSED GRAPH
class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int v = graph.length;
        List<List<Integer>> adjrev = new ArrayList<>();
        int[] indegree = new int[v];
        for(int i=0; i<v; i++){
            adjrev.add(new ArrayList<>());
        }
        for(int i=0; i<v; i++){
            for(int neighbour : graph[i]){
                adjrev.get(neighbour).add(i);
                indegree[i]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        List<Integer> safeNodes = new ArrayList<>();
        for(int i=0; i<v; i++){
            if(indegree[i] == 0){
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int node = q.peek();
            q.remove();
            safeNodes.add(node);
            for(int it : adjrev.get(node)){
                indegree[it]--;
                if(indegree[it] == 0){
                    q.add(it);
                }
            }
        }
        Collections.sort(safeNodes);
        return safeNodes;
    }
}