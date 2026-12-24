class Solution {
    public int countComponents(int n, int[][] edges) {
ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
for(int i=0;i<n;i++){
    adj.add(new ArrayList<>());
}
for(int[] e:edges){
    adj.get(e[0]).add(e[1]);
    adj.get(e[1]).add(e[0]);
}
boolean[] vis=new boolean[n];
int count=0;
for(int i=0;i<n;i++){
    if(!vis[i]){
        count++;
        dfs(i,adj,vis);
    }
}
return count;
    }
    void dfs(int node,ArrayList<ArrayList<Integer>> adj,boolean[] vis){
        vis[node]=true;
        for(int neigh:adj.get(node)){
            if(!vis[neigh])
            dfs(neigh,adj,vis);
        }
    }
}
