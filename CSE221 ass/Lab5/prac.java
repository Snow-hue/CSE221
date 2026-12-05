package Lab5;
import java.util.*;
import java.io.*;

public class prac {
    public static StringBuilder ans = new StringBuilder();
    public static int vtx;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        vtx = Integer.parseInt(st.nextToken());
        int root = Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for(int i = 0; i <= vtx; i++) {
            graph.add(new ArrayList<>());
        }

        for(int i = 0; i < vtx - 1; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        for(int i = 0; i <= vtx; i++) {
            Collections.sort(graph.get(i));
        }
        
        int[] parent = new int[vtx + 1];
        boolean[] visited = new boolean[vtx + 1];
        visited[root] = true;
        int[] order = new int[vtx];
        int idx = 0;
        parent[root] = -1;
        Queue<Integer> q = new ArrayDeque<>();

        q.offer(root);

        while(!q.isEmpty()) {
            int curr = q.poll();
            order[idx++] = curr;

            for(int child : graph.get(curr)) {
                if(!visited[child]) {
                    visited[child] = true;
                    parent[child] = curr;
                    q.offer(child);

                }
            }
        }

        int[] size = new int[vtx + 1];
        Arrays.fill(size, 1);
        for(int i = vtx - 1; i >= 0; i--) {
           int x = order[i];
           int p = parent[x];

           if(p != -1) {
            size[p] += size[x];
           }
        }

        int Q = Integer.parseInt(br.readLine());
        for(int i = 0; i < Q; i++) {
            int x = Integer.parseInt(br.readLine());
            pw.println(size[x]);
        }
        pw.close();
    }
}