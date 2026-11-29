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

        for(int i = 0; i < roads; i++) {
           st = new StringTokenizer(br.readLine());
           int u = Integer.parseInt(st.nextToken());
           int v = Integer.parseInt(st.nextToken());

           graph.get(u).add(v);
           graph.get(v).add(u); // undirected
        }

         for (int i = 1; i<= cities; i++) {
            Collections.sort(graph.get(i));
        } // sorting elems of each lists so smol comes first

        // arraylist creation done
        while(query-- > 0) {
        st = new StringTokenizer(br.readLine());
        int x = Integer.parseInt(st.nextToken());
        int y = Integer.parseInt(st.nextToken());

        if(bfs(graph, x, y)) {
          pw.println("YES");
        }
        else {
            pw.println("NO");
        }
    }
       pw.close();
    }
    public static boolean bfs(ArrayList<ArrayList<Integer>> graph, int src, int dest) {
        Queue<Integer> q = new ArrayDeque<>();
        boolean ok = false;
        boolean[] visited = new boolean[cities + 1];

        visited[src] = true;
        q.offer(src);

        while(!(q.isEmpty())) {
            int u = q.poll();
            if(u == dest) {
                ok = true;
                break;
            }

            for(int v : graph.get(u)) {
                if(!visited[v]) {
                    visited[v] = true;
                    q.offer(v);
                }
            }
        }
        return ok;
    }
}
