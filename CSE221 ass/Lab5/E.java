package Lab5;
import java.util.*;
import java.io.*;

public class E {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int nodes = Integer.parseInt(st.nextToken());
        int root = Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for (int i = 0; i <= nodes; i++) {
            graph.add(new ArrayList<Integer>());
        }

        for (int i = 0; i < nodes - 1; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        int[] order = new int[nodes];          // order[i] = i-th node visited (root first)
        int[] parent = new int[nodes + 1];     
        Queue<Integer> q = new ArrayDeque<>();
        int[] visited = new int[nodes + 1];    
        q.offer(root);
        visited[root] = 1;
        parent[root] = -1;                     // root has no parent
        int idx = 0;

        while (!q.isEmpty()) {
            int curr = q.poll();
            order[idx++] = curr;               // save the node in visit order
            for (int neighbor : graph.get(curr)) {
                if (visited[neighbor] != 1) {  
                    visited[neighbor] = 1;
                    q.offer(neighbor);
                    parent[neighbor] = curr;   
                }
            }
        }

        //subtree size for each node
        int[] size = new int[nodes + 1];
        Arrays.fill(size, 1);                  // every node counts itself as 1

        // Go through the BFS order BACKWARDS: deepest nodes come last in BFS,
        // so by the time we reach a node x, all its children were already
        // processed and size[x] is final (complete).
        for (int i = nodes - 1; i >= 0; i--) {
            int x = order[i];
            int p = parent[x];
            if (p != -1) {                     // root has no parent to add to
                size[p] += size[x];            // push x's finished size up to its parent
            }
        }

        int Q = Integer.parseInt(br.readLine());
        for (int i = 0; i < Q; i++) {
            int x = Integer.parseInt(br.readLine());
            pw.println(size[x]);
        }

        pw.close();
    }
}