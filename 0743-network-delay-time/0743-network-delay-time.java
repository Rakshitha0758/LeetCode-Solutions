class Tuple {
    int time;
    int node;

    Tuple(int time, int node) {
        this.time = time;
        this.node = node;
    }
}

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] time : times) {
            int from = time[0];
            int to = time[1];
            int t = time[2];
            adj.get(from-1).add(new int[] { to-1, t });
        }
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k - 1] = 0;
        PriorityQueue<Tuple> pq = new PriorityQueue<Tuple>((x, y) -> x.time - y.time);
        pq.add(new Tuple(0,k-1));
        while(!pq.isEmpty()){
            Tuple current = pq.peek();
            pq.remove();
            int time = current.time;
            int node = current.node;
            for(int[] neighbours : adj.get(node)){
                int newNode = neighbours[0];
                int newTime = time + neighbours[1];
                if(dist[newNode] > newTime){
                    dist[newNode] = newTime;
                    pq.add(new Tuple(newTime,newNode));
                }
            }
        }
        int ans = 0;
        for(int i=0; i<n; i++){
            if(dist[i] == Integer.MAX_VALUE){
                return -1;
            }else{
                ans = Math.max(ans,dist[i]);
            }
        }
        return ans;
    }
}