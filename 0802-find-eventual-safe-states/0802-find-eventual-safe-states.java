class Solution {
    public boolean dfs(int node, int[][] graph, int[] state){
        if(state[node] == 1) return false; // 1->unsafe
        if(state[node] == 2) return true; // 2-> safe
        state[node] = 1;
        for(int neighbours : graph[node]){
            if(!dfs(neighbours,graph,state)){
                return false;
            }
        }
        state[node] = 2;
        return true;
    }
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int v = graph.length;
        int[] state = new int[v];
        List<Integer> ans = new ArrayList<>();
        for(int i=0; i<v; i++){
            if(dfs(i,graph,state)){
                ans.add(i);
            }
        }
        return ans;
    }
}