package Lab7;
import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());

        int[] w = new int[n + 1];
        st = new StringTokenizer(br.readLine());
        for(int i = 1; i <= n; i++) {
            w[i] = Integer.parseInt(st.nextToken());
        }

        ArrayList<ArrayList<int[]>> graph = new ArrayList<>();
        for(int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        for(int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());

            graph.get(u).add(new int[] {v, w[v]});
        }

        long[] dist = new long[n + 1];
        int[] parent = new int[n + 1];
        Arrays.fill(dist, Long.MAX_VALUE);

        // x - distance and y - node
        PriorityQueue<long[]> pq = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0])); // compares and pops shorter one
        dist[s] = 0; // shortest distance so far from s to x
        pq.offer(new long[] {0, s});

        while(!pq.isEmpty()) {
            long[] top = pq.poll();
            int curr = (int) top[1];
            if(top[0] > dist[curr]) continue;

            for(int[] edge : graph.get(curr)) {
                int to = edge[0];
                int weight = edge[1];

                if(dist[curr] + weight < dist[to]) {
                    dist[to] = dist[curr] + weight;
                    parent[to] = curr;
                    pq.offer(new long[] {dist[to], to});
                }
            }
        }

        if(dist[d] == Long.MAX_VALUE) {
            pw.println(-1);
        }
        else {
            int sum = 0;
            for(int x = d; x != s; x = parent[x]) {
                sum += w[x];
            }
            sum += w[s];
            pw.println(sum);
        }
        pw.close();
    }
}
