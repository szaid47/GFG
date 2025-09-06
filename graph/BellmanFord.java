// User function Template for Java
import java.util.*;
class BellmanFord {
    public int[] bellmanFord(int V, int[][] edges, int src) {
        // code here

        int[] dist = new int[V];
        for (int i = 0; i < V; i++) {
            dist[i] = (int) (1e8);
        }
        dist[src] = 0;
        for (int i = 0; i < V - 1; i++) {
            for (int[] itr : edges) {
                int u = itr[0];
                int v = itr[1];
                int w = itr[2];
                if (dist[u] != 1e8 && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                }
            }
        }

        for (int[] itr : edges) {
            int u = itr[0];
            int v = itr[1];
            int w = itr[2];
            if (dist[u] != 1e8 && dist[u] + w < dist[v]) {
                int[] temp = new int[1];
                temp[0] = -1;
                return temp;
            }
        }
        return dist;
    }
}
