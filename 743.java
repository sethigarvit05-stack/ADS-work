
import java.util.*;

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        // Create adjacency list
        List<List<int[]>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] t : times) {
            int u = t[0];
            int v = t[1];
            int w = t[2];

            adj.get(u).add(new int[]{v, w});
        }

        // Distance array
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);

        // Min heap: {distance, node}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        dist[k] = 0;
        pq.offer(new int[]{0, k});

        // Dijkstra's algorithm
        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int time = curr[0];
            int node = curr[1];

            if (time > dist[node]) {
                continue;
            }

            for (int[] neighbor : adj.get(node)) {

                int next = neighbor[0];
                int weight = neighbor[1];

                if (time + weight < dist[next]) {

                    dist[next] = time + weight;

                    pq.offer(new int[]{dist[next], next});
                }
            }
        }

        // Find maximum distance
        int ans = 0;

        for (int i = 1; i <= n; i++) {

            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }

            ans = Math.max(ans, dist[i]);
        }

        return ans;
    }
}
