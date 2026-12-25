class Tuple {
    long d;
    int node;

    Tuple(long d, int node) {
        this.d = d;
        this.node = node;
    }
}

class Solution {
    public int countPaths(int n, int[][] roads) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] road : roads) {
            adj.get(road[0]).add(new int[] { road[1], road[2] });
            adj.get(road[1]).add(new int[] { road[0], road[2] });
        }
        int mod = (int) 1e9 + 7;
        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[0] = 0;
        int[] ways = new int[n];
        Arrays.fill(ways, 0);
        ways[0] = 1;
        PriorityQueue<Tuple> pq = new PriorityQueue<Tuple>((x, y)->Long.compare(x.d,y.d));
        pq.add(new Tuple(0, 0));
        while (!pq.isEmpty()) {
            Tuple curr = pq.peek();
            pq.remove();
            long d = curr.d;
            int node = curr.node;
            for (int[] neighbour : adj.get(node)) {
                int newNode = neighbour[0];
                long distance = d + neighbour[1];
                if(d > dist[node]) continue;
                if (distance < dist[newNode]) {
                    dist[newNode] = distance;
                    pq.add(new Tuple(dist[newNode], newNode));
                    ways[newNode] = ways[node];
                } else if (distance == dist[newNode]) {
                    ways[newNode] = (ways[node] + ways[newNode]) % mod;
                }
            }
        }
        return ways[n - 1];
    }
}