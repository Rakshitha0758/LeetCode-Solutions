class DisjointSet{
    List<Integer> parent = new ArrayList<>();
    List<Integer> size = new ArrayList<>();
    public DisjointSet(int n){
        for(int i=0; i<n; i++){
            parent.add(i);
            size.add(1);
        }
    }
    public int findParent(int node){
        if(node == parent.get(node)){
            return node;
        }
        int ultimateParent = findParent(parent.get(node));
        parent.set(node, ultimateParent);
        return ultimateParent;
    }
    public boolean unionBySize(int u, int v){
        int ulp_u = findParent(u);
        int ulp_v = findParent(v);
        if(ulp_u == ulp_v) return false;
        if(size.get(ulp_u) > size.get(ulp_v)){
            parent.set(ulp_v , ulp_u);
            size.set(ulp_u , size.get(ulp_u) + size.get(ulp_v));
        }else{
            parent.set(ulp_u , ulp_v);
            size.set(ulp_v, size.get(ulp_v) + size.get(ulp_u));
        }
        return true;
    }
}
class Solution {
    public int removeStones(int[][] stones) {
        int n = stones.length;
        int components = n;
        DisjointSet ds = new DisjointSet(n);
        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                if(stones[i][0] == stones[j][0] || stones[i][1] == stones[j][1]){
                    if(ds.unionBySize(i , j)){
                        components--;
                    }
                }
            }
        }
        return n - components;
    }
}