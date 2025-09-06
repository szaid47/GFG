
import java.util.*;
class Solution {
    public boolean dfs(int node, List<List<Integer>> adj, int vis[]) {
        vis[node] = 1;
        for (int nei : adj.get(node)) {
            if (vis[nei] == 1) {
                return true;
            } else if (vis[nei] == 0 && dfs(nei, adj, vis)) {
                return true;
            }
        }
        vis[node] = 2;
        return false;
    }

    public boolean isCyclic(int V, int[][] edges) {
        // code here
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
        }

        int[] vis = new int[V];
        for (int i = 0; i < V; i++) {
            if (vis[i] == 0 && dfs(i, adj, vis)) {
                return true;
            }
        }
        return false;
    }
}