package Lab5;
import java.util.*;
import java.io.*;

public class D {
    public static StringBuilder path = new StringBuilder();
    public static int vtx;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());

        vtx = Integer.parseInt(st.nextToken());
        int edge = Integer.parseInt(st.nextToken());
        int src = Integer.parseInt(st.nextToken());
        int dest = Integer.parseInt(st.nextToken());
        int must = Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for(int i = 0; i <= vtx; i++) {
            graph.add(new ArrayList<>());
        }

        int[] u = new int[edge];
        int[] v = new int[edge];

        for(int i = 0; i < edge; i++) {
            st = new StringTokenizer(br.readLine());
            u[i] = Integer.parseInt(st.nextToken());
            v[i] = Integer.parseInt(st.nextToken());
        }

        for(int i = 0; i < edge; i++) {
            graph.get(u[i]).add(v[i]);
        }

        for(int i = 1; i <= vtx; i++) {
            Collections.sort(graph.get(i));
        }
        // arraylist creating done

        path.append(src).append(" ");
        int a = bfs(graph, src, must);
        int b = bfs(graph, must, dest);

        if(a == -1 || b == -1) {
           pw.println(-1);
        }
        else {
           pw.println(a + b);
           pw.println(path);
        }
        pw.close();
    }
    public static int bfs(ArrayList<ArrayList<Integer>> graph, int src, int dest) {
        int count = 0;
        boolean[] visited = new boolean[vtx + 1];
        int[] parent = new int[vtx + 1];
        visited[src] = true;
        parent[src] = -1;
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(src);

        while(!q.isEmpty()) {
            int curr = q.poll();

            for(int neighbor : graph.get(curr)) {
                if(!visited[neighbor]) {
                    visited[neighbor] = true;
                    parent[neighbor] = curr;
                    q.offer(neighbor);
                }
            }
        } // bfs

        int temp = dest;
        Deque<Integer> stack = new ArrayDeque<>();
        if(parent[dest] != 0) {
            while(temp != src) {
               stack.push(temp);
               temp = parent[temp];
            }
        }
        else {
            return -1;
        }
        while(!stack.isEmpty()) {
           path.append(stack.pop()).append(" ");
           count++;
        }
        return count;
    }
}
