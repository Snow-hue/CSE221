package Lab7;
import java.util.*;
import java.io.*;

public class A {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());

        int[] u = new int[m];
        int[] v = new int[m];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < m; i++) {
            u[i] = Integer.parseInt(st.nextToken());
        }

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
            pw.println(dist[d]);
            ArrayList<Integer> path = new ArrayList<>();
            for(int x = d; x != s; x = parent[x]) {
                path.add(x);
            }
            path.add(s);
            Collections.reverse(path);
            

            StringBuilder sb = new StringBuilder();
            for (int x : path) sb.append(x).append(" ");
            pw.println(sb.toString().trim());
        }
        
        pw.close();
    }
}
