package Lab5;
import java.util.*;
import java.io.*;

public class UndirectedG {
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

        for(int i = 0; i < edges; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            
            // 1. Add edges in BOTH directions for an undirected graph
            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        color = new int[nodes + 1];
        for(int i = 1; i <= nodes; i++) {
            if(color[i] == 0) { // Only visit white (unvisited) nodes
                dfs(graph, i, -1); // Pass -1 as the parent of the starting node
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

    // 2. Added 'parent' parameter to avoid mistaking the incoming edge for a cycle
    public static void dfs(ArrayList<ArrayList<Integer>> graph, int u, int parent) {
        color[u] = 1; // Mark as grey (currently processing)

        for(int v : graph.get(u)) {
            // Skip the immediate parent we just came from
            if(v == parent) {
                continue;
            }
            
            // If neighbor is grey (or already visited) and not parent -> cycle!
            if(color[v] == 1) {
                cycle = true; 
                break;
            }
            
            // If neighbor is white, explore deeper passing 'u' as the new parent
            if(color[v] == 0) {
                dfs(graph, v, u);
            }
        }
        
        if(cycle) return;
        color[u] = 2; // Mark as black (finished processing)
    }
}
// 0 -> white (new)
// 1 -> grey (processing)
// 2 -> black (finished processing)
