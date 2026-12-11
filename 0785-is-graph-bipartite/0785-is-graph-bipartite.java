class Solution {
    public boolean dfs(int node, int col, int[] color, List<List<Integer>> adj) {
        color[node] = col;
        for (int it : adj.get(node)) {
            if (color[it] == -1) {
                if (dfs(it, 1 - col, color, adj) == false)
                    return false;
            } else if (color[it] == col) {
                return false;
            }
        }
        return true;
    }

    public boolean isBipartite(int[][] graph) {
        int v = graph.length;
        int[] color = new int[v];
        for (int i = 0; i < color.length; i++) {
            color[i] = -1;
        }
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < v; i++) {
            for (int j : graph[i]) {
                adj.get(i).add(j);
            }
        }
        for (int i = 0; i < v; i++) {
            if (color[i] == -1) {
                if (dfs(i, 0, color, adj) == false)
                    return false;
            }
        }
        return true;
    }
}