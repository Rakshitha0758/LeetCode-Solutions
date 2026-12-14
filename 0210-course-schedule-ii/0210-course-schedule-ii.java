class Solution {
    public boolean dfs(int node, Stack<Integer> st, int[] vis, List<List<Integer>> adj, int[] pathVis) {
        vis[node] = 1;
        pathVis[node] = 1;
        for (int neighbour : adj.get(node)) {
            if (vis[neighbour] == 0) {
                if(!dfs(neighbour, st, vis, adj, pathVis)){
                    return false;
                }
            }else if(pathVis[neighbour] == 1){
                return false;
            }
        }
         pathVis[node] = 0;
        st.push(node);
        return true;
    }

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int v = numCourses;
        Stack<Integer> st = new Stack<>();
        int[] pathVis = new int[v];
        int[] vis = new int[v];
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] pair : prerequisites) {
            int course = pair[0];
            int prerequisite = pair[1];
            adj.get(prerequisite).add(course);
        }
        for (int i = 0; i < v; i++) {
            if (vis[i] == 0) {
                if(!dfs(i, st, vis, adj, pathVis)){
                    return new int[0];
                }
            }
        }
        int[] order = new int[st.size()];
        for (int i = 0; i < order.length; i++) {
            order[i] = st.pop();
        }
        return order;
    }
}