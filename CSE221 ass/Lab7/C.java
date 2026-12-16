package Lab7;
import java.util.*;
import java.io.*;

public class C {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<int[]>> graph = new ArrayList<>();
        for(int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        for(int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());

            graph.get(u).add(new int[] {v, w});
            graph.get(v).add(new int[] {u, w});
        }

        long[] dist = new long[n + 1];
        Arrays.fill(dist, Long.MAX_VALUE);
        PriorityQueue<long[]> pq = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0]));
        dist[1] = 0;
        pq.offer(new long[] {0, 1});

        while(!pq.isEmpty()) {
            long[] top = pq.poll();
            int curr = (int) top[1];
            if(top[0] > dist[curr]) continue;

            for(int[] edge : graph.get(curr)) {
                int to = edge[0];
                int weight = edge[1];

                int danger = Math.max((int)dist[curr], (int)weight);
                if(danger < dist[to]) {
                    dist[to] = danger;
                    pq.offer(new long[] {dist[to], to});
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for(int i = 1; i <= n; i++) {
            if(dist[i] == Long.MAX_VALUE) {
                sb.append(-1 + " ");
            }
            else {
                sb.append(dist[i] + " ");
            }
        }
        pw.println(sb);
        pw.close();
    }
}
