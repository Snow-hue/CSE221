package Lab7;
import java.util.*;
import java.io.*;

public class E {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] u = new int[m];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < m; i++) {
            u[i] = Integer.parseInt(st.nextToken());
        }

        int[] v = new int[m];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < m; i++) {
            v[i] = Integer.parseInt(st.nextToken());
        }

        int[] w = new int[m];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < m; i++) {
            w[i] = Integer.parseInt(st.nextToken());
        }

        ArrayList<ArrayList<int[]>> graph = new ArrayList<>();
        for(int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        for(int i = 0; i < m; i++) {
            graph.get(u[i]).add(new int[] {v[i], w[i]});
        }

        // dist[x][p] = shortest distance to x where the last edge had parity p (0 even, 1 odd)
        long[][] dist = new long[n + 1][2];
        for(int i = 0; i <= n; i++) Arrays.fill(dist[i], Long.MAX_VALUE);

        // entry = {distance, node, parity}
        PriorityQueue<long[]> pq = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0]));

        // no edge used yet at node 1, so both parities start at 0
        dist[1][0] = 0;
        dist[1][1] = 0;
        pq.offer(new long[] {0, 1, 0});
        pq.offer(new long[] {0, 1, 1});

        while(!pq.isEmpty()) {
            long[] top = pq.poll();
            int curr = (int) top[1];
            int p = (int) top[2];

            if(top[0] > dist[curr][p]) continue; // stale entry

            for(int[] edge : graph.get(curr)) {
                int to = edge[0];
                int weight = edge[1];
                int np = weight % 2; // parity of this edge

                if(np == p) continue; // same parity as last edge, not allowed

                if(dist[curr][p] + weight < dist[to][np]) {
                    dist[to][np] = dist[curr][p] + weight;
                    pq.offer(new long[] {dist[to][np], to, np});
                }
            }
        }

        long ans = Math.min(dist[n][0], dist[n][1]);
        if(ans == Long.MAX_VALUE) {          
            pw.println(-1);
        } else {
            pw.println(ans);
        }

        pw.close();
    }
}
