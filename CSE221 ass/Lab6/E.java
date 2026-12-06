package Lab6;
import java.util.*;
import java.io.*;

public class E {
    static int[] dist;
    static StringBuilder minDist = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for(int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        for(int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        st = new StringTokenizer(br.readLine()); // src ip

        // dest nodes
        StringTokenizer end = new StringTokenizer(br.readLine());
        int[] dest = new int[d];
        for(int i = 0; i < d; i++) {
            dest[i] = Integer.parseInt(end.nextToken());
        }

        // for each src
        Queue<Integer> q = new ArrayDeque<>();
        dist = new int[n + 1];
        Arrays.fill(dist, -1);
        
        for(int i = 0; i < s; i++) {
            int src = Integer.parseInt(st.nextToken());
            dist[src] = 0;
            q.offer(src);
        }

        while(!q.isEmpty()) {
            int curr = q.poll();

            for(int v : graph.get(curr)) {
                if(dist[v] == -1) {
                    dist[v] = dist[curr] + 1;
                    q.offer(v);
                }
            }
        }

        for(int i = 0; i < dest.length; i++) {
            minDist.append(dist[dest[i]]).append(" ");
        }
        
        pw.println(minDist);
        pw.close();
    }
}
