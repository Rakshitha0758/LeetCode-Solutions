class Tuple{
    int price;
    int node;
    int flightsTaken;
    Tuple(int price, int node, int flightsTaken){
        this.price = price;
        this.node = node;
        this.flightsTaken = flightsTaken;
    }
}
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] flight : flights){
            int from = flight[0];
            int to = flight[1];
            int price = flight[2];
            adj.get(from).add(new int[]{to,price});
        }
        int[][] dist = new int[n][k+2];
        for(int i=0; i<n;i++){
            Arrays.fill(dist[i],Integer.MAX_VALUE);
        }
        dist[src][0] = 0;
        PriorityQueue<Tuple> pq = new PriorityQueue<Tuple>((x,y) -> x.price - y.price);
        pq.add(new Tuple(0,src,0)); // price,node
        while(!pq.isEmpty()){
            Tuple city = pq.peek();
            pq.remove();
            int price = city.price;
            int node = city.node;
            int flightsTaken = city.flightsTaken;
            if(node == dst){
                return price;
            }
            if(flightsTaken >= k+1){
                continue;
            }
            for(int[] neighbour : adj.get(node)){
                int nextNode = neighbour[0];
                int flightPrice = neighbour[1];
                int newPrice = price + flightPrice;
                int newFlightsTaken = flightsTaken + 1;
                if(dist[nextNode][newFlightsTaken] > newPrice){
                    dist[nextNode][newFlightsTaken] = newPrice;
                    pq.add(new Tuple(newPrice,nextNode,newFlightsTaken));
                }
            }
        }
        return -1;
    }
}