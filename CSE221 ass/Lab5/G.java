package Lab5;
import java.util.*;
import java.io.*;

public class G {
    public static boolean[] visited;
    public static int[] color;
    public static boolean cycle = false;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int nodes = Integer.parseInt(st.nextToken());
        int edges = Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for(int i = 0; i <= nodes; i++) {
            graph.add(new ArrayList<>());
        }

        int[] u = new int[edges];
        int[] v = new int[edges];

        for(int i = 0; i < edges; i++) {
           st = new StringTokenizer(br.readLine());
           u[i] = Integer.parseInt(st.nextToken());
           v[i] = Integer.parseInt(st.nextToken());
           graph.get(u[i]).add(v[i]);
        }

        visited = new boolean[nodes + 1];
        color = new int[nodes + 1];
        for(int i = 1; i <= nodes; i++) {
            if(color[i] == 0) { // only visit white ones
             dfs(graph, i);
            }
             if(cycle) break;
        }
       
        if(cycle) {
            pw.println("YES");
        }
        else {
            pw.println("NO");
        }

        pw.close();
    }
    public static void dfs(ArrayList<ArrayList<Integer>> graph, int u) {
        visited[u] = true;
         color[u] = 1;

        for(int v : graph.get(u)) {
            if(color[v] == 1) {
                cycle = true; // found grey so cycle exist in current cycle
                break;
            }
            if(!(visited[v])) {
            dfs(graph, v);
            }
        }
        if(cycle) return;
        color[u] = 2;
    }
}
// 0 -> white (new)
// 1 -> grey (processing)
// 2 -> black (finished processing)