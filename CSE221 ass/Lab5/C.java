package Lab5;
import java.util.*;
import java.io.*;

public class C {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int vtx = Integer.parseInt(st.nextToken());
        int edges = Integer.parseInt(st.nextToken());
        int src = Integer.parseInt(st.nextToken());
        int dest = Integer.parseInt(st.nextToken());

        int[] u = new int[edges];
        int[] v = new int[edges];

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < edges; i++) {
           u[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < edges; i++) {
           v[i] = Integer.parseInt(st.nextToken());
        }

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for(int i = 0; i <= vtx; i++) {
            graph.add(new ArrayList<>());
        }

        for(int i = 0; i < edges; i++) {
            int v1 = u[i];
            int v2 = v[i];
            graph.get(v1).add(v2);
            graph.get(v2).add(v1);
        }

        for (int i = 1; i <= vtx; i++) {
            Collections.sort(graph.get(i));
        }

        int[] dist = new int[vtx + 1];
        int[] parent = new int[vtx + 1];
        Queue<Integer> q = new ArrayDeque<>();
        boolean[] visited = new boolean[vtx + 1];
        visited[src] = true;
        parent[src] = -1;
        q.offer(src);
        //StringBuilder ans = new StringBuilder();

        while(!(q.isEmpty())) {
            int curr = q.poll();
            //ans.append(curr).append(" ");

            for(int neighbor : graph.get(curr)) {
                if(!visited[neighbor]) {
                    parent[neighbor] = curr; // who discovered me?
                    visited[neighbor] = true;
                    q.offer(neighbor);
                }
            }
        }
        int temp = dest; // traversing from end because its 
        // guaranteed it has a parent and no choices to make like start
        Deque<Integer> stack = new ArrayDeque<>();
        if(parent[dest] != 0) {
            while(temp != src) {
            stack.push(temp); // pushing current node
            temp = parent[temp]; // update temp to nodes parent
            }
            stack.push(src);
        }

        StringBuilder path = new StringBuilder();
        int count = 0;
        while(!stack.isEmpty()) {
            path.append(stack.pop()).append(" "); // stack pops in reverse so dest to start
            // becomes start to dest
            count++;
        }
        pw.println(count - 1); // we are counting edges/roads so n - 1
        pw.print(path);
        pw.close();
    }
}
