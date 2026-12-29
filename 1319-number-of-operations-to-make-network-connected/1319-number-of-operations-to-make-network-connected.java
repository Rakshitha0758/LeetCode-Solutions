class DisjointSet{
    List<Integer> size = new ArrayList<>();
    List<Integer> parent = new ArrayList<>();
    public DisjointSet(int n){
        for(int i=0; i<n; i++){
            size.add(1);
            parent.add(i);
        }
    }
    public int findParent(int node){
        if(node == parent.get(node)){
            return node;
        }
        int ultimateParent = findParent(parent.get(node));
        parent.set(node,ultimateParent);
        return ultimateParent;
    }
    public void unionBySize(int u, int v){
        int ulp_u = findParent(u);
        int ulp_v = findParent(v);
        if(ulp_u == ulp_v) return;
        if(size.get(ulp_u) > size.get(ulp_v)){
            parent.set(ulp_v,ulp_u);
            int sizeU = size.get(ulp_u);
            int sizeV = size.get(ulp_v);
            size.set(ulp_u , sizeU + sizeV);
        }else{
            parent.set(ulp_u,ulp_v);
            int sizeU = size.get(ulp_u);
            int sizeV = size.get(ulp_v);
            size.set(ulp_v , sizeU + sizeV);
        }
    }
}
class Solution {
    public int makeConnected(int n, int[][] connections) {
        int con = connections.length;
        if(con < n-1){
            return -1;
        }
        int extraEdge = 0;
        DisjointSet ds = new DisjointSet(n);
        for(int[] connection : connections){
            int u = connection[0];
            int v = connection[1];
            if(ds.findParent(u) != ds.findParent(v)){
                ds.unionBySize(u,v);
            }else{
                extraEdge++;
            }
        }
        int components = 0;
        for(int i=0; i<n; i++){
            if(ds.findParent(i) == i){
                components++;
            }
        }
        if(components-1 <= extraEdge){
            return components-1;
        }
        return -1;
    }
}