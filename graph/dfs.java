import java.util.*;
class Solution {
    // Function to return a list containing the DFS traversal of the graph.
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int v = adj.size();
        boolean[] vis = new boolean[v+1];
        ArrayList<Integer> ls = new ArrayList<>();
        dfsutil(0,vis,adj,ls);
        return ls;
    }
    public static void dfsutil(int node,boolean vis[],ArrayList<ArrayList<Integer>> adj,ArrayList<Integer> ls){
        vis[node] = true;
        ls.add(node);
        for(int itr : adj.get(node)){
            if(vis[itr]==false){
                dfsutil(itr,vis,adj,ls);
            }
        }
    }
}