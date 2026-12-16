package Lab7;
import java.util.*;
import java.io.*;

public class F {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());
        int dest = Integer.parseInt(st.nextToken());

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
            graph.get(v).add(new int[] {u, w}); // bidirectional
        }

        long[] dist1 = new long[n + 1]; // shortest
        long[] dist2 = new long[n + 1]; // second shortest (strictly greater)
        Arrays.fill(dist1, Long.MAX_VALUE);
        Arrays.fill(dist2, Long.MAX_VALUE);

        PriorityQueue<long[]> pq = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0]));
        dist1[s] = 0;
        pq.offer(new long[] {0, s});

        while(!pq.isEmpty()) {
            long[] top = pq.poll();
            long cd = top[0];
            int curr = (int) top[1];

            if(cd > dist2[curr]) continue; // worse than both known values, stale

            for(int[] edge : graph.get(curr)) {
                int to = edge[0];
                long nd = cd + edge[1];

                if(nd < dist1[to]) {
                    dist2[to] = dist1[to];
                    dist1[to] = nd;
                    pq.offer(new long[] {nd, to});
                }
                else if(nd > dist1[to] && nd < dist2[to]) {
                    dist2[to] = nd;
                    pq.offer(new long[] {nd, to});
                }
            }
        }

        if(dist2[dest] == Long.MAX_VALUE) {
            pw.println(-1);
        } else {
            pw.println(dist2[dest]);
        }
        pw.close();
    }
}