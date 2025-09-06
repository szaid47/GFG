import java.util.*;

class Solution {
    // Function to return Breadth First Search Traversal of given graph.
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        ArrayList<Integer> bfs = new ArrayList<>();
        int v = adj.size();
        boolean[] vis = new boolean[v];
        Queue<Integer> q = new LinkedList<Integer>();
        
        q.add(0);
        vis[0] = true;
        
        while(!q.isEmpty()){
            int node = q.poll();
            bfs.add(node);
            
            for(int itr : adj.get(node)){
                if(vis[itr]==false){
                    vis[itr] = true;
                    q.add(itr);
                }
            }
        }
        return bfs;
    }
}