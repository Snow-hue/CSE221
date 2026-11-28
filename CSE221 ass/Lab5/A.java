package Lab5;
import java.util.*;
import java.io.*;

public class A {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int cities = Integer.parseInt(st.nextToken());
        int roads = Integer.parseInt(st.nextToken());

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

        Queue<Integer> q = new ArrayDeque<>();
        boolean[] visited = new boolean[cities + 1];
        StringBuilder ans = new StringBuilder();

        // cities is from 0-4
        visited[1] = true;
        q.offer(1);

        while(!(q.isEmpty())) {
            int u = q.poll();
            ans.append(u).append(" ");

            for(int v : graph.get(u)) {
                if(!visited[v]) {
                    visited[v] = true;
                    q.offer(v);
                }
            }
        }
       pw.println(ans);
       pw.close();
    }
}
