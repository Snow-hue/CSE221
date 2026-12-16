package Lab7;
import java.util.*;
import java.io.*;

public class B {
    static int n;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());
        int t = Integer.parseInt(st.nextToken());

        int[] u = new int[m];
        int[] v = new int[m];
        int[] w = new int[m];
       
        for(int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            u[i] = Integer.parseInt(st.nextToken());
            v[i] = Integer.parseInt(st.nextToken());
            w[i] = Integer.parseInt(st.nextToken());
        }

        ArrayList<ArrayList<int[]>> graph = new ArrayList<>();
        for(int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        for(int i = 0; i < m; i++) {
            graph.get(u[i]).add(new int[] {v[i], w[i]});
        }

        long[] distA = dijkstra(graph, s);
        long[] distB = dijkstra(graph, t);

        long bestTime = Long.MAX_VALUE;
        int bestNode = -1;

        for (int x = 1; x <= n; x++) {
        if (distA[x] == Long.MAX_VALUE || distB[x] == Long.MAX_VALUE) continue; // one can't reach x

        long time = Math.max(distA[x], distB[x]);

        if (time < bestTime) {      // strictly better time
            bestTime = time;
            bestNode = x;
        }
        // on a tie we keep the old node, and since x goes 1..n, it's already the smaller one
        }

        if (bestNode == -1) {
            pw.println(-1);
        }
        else {
            pw.println(bestTime + " " + bestNode);
        }
        
        pw.close();
    }
    public static long[] dijkstra(ArrayList<ArrayList<int[]>> graph, int src) {
        long[] dist = new long[n + 1];
        Arrays.fill(dist, Long.MAX_VALUE);

        // x - distance and y - node
        PriorityQueue<long[]> pq = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0])); // compares and pops shorter one
        dist[src] = 0; // shortest distance so far from s to x
        pq.offer(new long[] {0, src});

        while(!pq.isEmpty()) {
            long[] top = pq.poll();
            int curr = (int) top[1];
            if(top[0] > dist[curr]) continue;

            for(int[] edge : graph.get(curr)) {
                int to = edge[0];
                int weight = edge[1];

                if(dist[curr] + weight < dist[to]) {
                    dist[to] = dist[curr] + weight;
                    pq.offer(new long[] {dist[to], to});
                }
            }
        }
       return dist;
    }
}
