package Lab5;
import java.util.*;
import java.io.*;

public class B {
    public static boolean[] visited;
    public static StringBuilder ans = new StringBuilder();
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int cities = Integer.parseInt(st.nextToken());
        int roads = Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for(int i = 0; i <= cities; i++) {
            graph.add(new ArrayList<>());
        }

        int[] u = new int[roads]; // start edge
        int[] v = new int[roads];  // end edge

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < roads; i++) {
            u[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < roads; i++) {
            v[i] = Integer.parseInt(st.nextToken());
        }

        // cities are vertices
        for(int i = 0; i < roads; i++) {
            graph.get(u[i]).add(v[i]);
            graph.get(v[i]).add(u[i]);
        }

        // new arraylist on each vertices
        for(int i = 1; i <= cities; i++) {
            Collections.sort(graph.get(i));
        }

        visited = new boolean[cities + 1];
        dfs(graph, 1);
        pw.print(ans);
        pw.close();
    }
    public static void dfs(ArrayList<ArrayList<Integer>> graph, int u) {
        visited[u] = true;
        ans.append(u).append(" ");

        for(int v : graph.get(u)) {
            if(!(visited[v])) {
            dfs(graph, v);
            }
        }
    }
}
