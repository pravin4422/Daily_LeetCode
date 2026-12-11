import java.util.*;

class Solution {
    public int countPaths(int n, int[][] roads) {

        final int MOD = 1_000_000_007;

        List<int[]>[] adj = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int[] road : roads) {
            int u = road[0];
            int v = road[1];
            int w = road[2];

            adj[u].add(new int[]{v, w});
            adj[v].add(new int[]{u, w});
        }

        long[] dist = new long[n];
        long[] ways = new long[n];

        Arrays.fill(dist, Long.MAX_VALUE);

        dist[0] = 0;
        ways[0] = 1;

        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[1], b[1])
        );

        pq.offer(new long[]{0, 0});

        while (!pq.isEmpty()) {

            long[] curr = pq.poll();

            int node = (int) curr[0];
            long time = curr[1];

            if (time > dist[node]) {
                continue;
            }

            for (int[] edge : adj[node]) {

                int next = edge[0];
                long newTime = time + edge[1];

                if (newTime < dist[next]) {

                    dist[next] = newTime;
                    ways[next] = ways[node];

                    pq.offer(new long[]{next, newTime});

                } else if (newTime == dist[next]) {

                    ways[next] = (ways[next] + ways[node]) % MOD;
                }
            }
        }

        return (int) (ways[n - 1] % MOD);
    }
}