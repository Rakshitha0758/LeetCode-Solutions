class Node{
    int row;
    int col;
    int dist;
    Node(int row, int col, int dist){
        this.row = row;
        this.col = col;
        this.dist = dist;
    }
}
class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if(grid[0][0] == 1) return -1;
        if(grid[n-1][n-1] == 1) return -1;
        int[][] dist = new int[n][n];
        for(int[] row : dist){
            Arrays.fill(row,Integer.MAX_VALUE);
        }
        dist[0][0] = 1;
        int[] drow = {0,0,-1,+1,-1,-1,+1,+1};
        int[] dcol = {+1,-1,0,0,+1,-1,+1,-1};
        Queue<Node> q = new LinkedList<>();
        q.add(new Node(0,0,1));
        while(!q.isEmpty()){
            Node current = q.peek();
            int r = current.row;
            int c = current.col;
            int d = current.dist;
            q.remove();
            for(int i=0; i<8; i++){
                int nrow = r + drow[i];
                int ncol = c + dcol[i];
                if(nrow >=0 && nrow < n && ncol >=0 && ncol < n && grid[nrow][ncol] == 0){
                    if(dist[nrow][ncol] > d + 1){
                        dist[nrow][ncol] = d+1;
                        q.add(new Node(nrow,ncol,dist[nrow][ncol]));
                    }
                }
            }
        }
        if(dist[n-1][n-1] == Integer.MAX_VALUE){
            return -1;
        }
        return dist[n-1][n-1];
    }
}