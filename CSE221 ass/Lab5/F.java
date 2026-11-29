package Lab5;
import java.util.*;
import java.io.*;

public class F {
    static int cities;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        cities = Integer.parseInt(st.nextToken());
        int roads = Integer.parseInt(st.nextToken());
        int query = Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i <= cities; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < roads; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());

            graph.get(u).add(v);
            graph.get(v).add(u); // undirected
        }

        // label every city with its component number (done ONCE)
        int[] comp = new int[cities + 1];   // 0 = not labeled yet
        int id = 0;
        for (int i = 1; i <= cities; i++) {
            if (comp[i] == 0) {
                id++;
                bfs(graph, i, comp, id);
            }
        }

        // each query is now just a comparison
        while (query-- > 0) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());

            if (comp[x] == comp[y]) {
                pw.println("YES");
            } else {
                pw.println("NO");
            }
        }
        pw.close();
    }

    // marks every node reachable from src with the given component id
    public static void bfs(ArrayList<ArrayList<Integer>> graph, int src, int[] comp, int id) {
        Queue<Integer> q = new ArrayDeque<>();
        comp[src] = id;
        q.offer(src);

        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v : graph.get(u)) {
                if (comp[v] == 0) {   // not labeled = not visited
                    comp[v] = id;
                    q.offer(v);
                }
            }
        }
    }
}