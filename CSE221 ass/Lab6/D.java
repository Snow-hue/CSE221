package Lab6;
import java.util.*;
import java.io.*;
 
public class D {
    static ArrayList<ArrayList<Integer>> graph;
    static int n;
    static int[] dist;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int n = Integer.parseInt(br.readLine());
 
        graph = new ArrayList<>();
        for(int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }
 
        for(int i = 0; i < n - 1; i++) {
           StringTokenizer st = new StringTokenizer(br.readLine());
           int u = Integer.parseInt(st.nextToken());
           int v = Integer.parseInt(st.nextToken());
 
           graph.get(u).add(v);
           graph.get(v).add(u);
        }
        dist = new int[n + 1];
        int a = bfs(1);          // farthest from node 1
        int b = bfs(a);          // farthest from a
        int diameter = dist[b];  // dist[] now holds distances from a
 
        pw.println(diameter);
        pw.println(a + " " + b);
        pw.close();
    }
    // BFS from src; fills dist[] and returns the farthest node
    static int bfs(int src) {
        Arrays.fill(dist, -1);
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(src);
        dist[src] = 0;
        int far = src;
 
        while (!q.isEmpty()) {
            int cur = q.poll();
            if (dist[cur] > dist[far]) far = cur;
 
            for (int nb : graph.get(cur)) {
                if (dist[nb] == -1) {
                    dist[nb] = dist[cur] + 1;
                    q.offer(nb);
                }
            }
        }
        return far;
    }
}