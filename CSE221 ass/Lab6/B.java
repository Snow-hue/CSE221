
package Lab6;
import java.util.*;
import java.io.*;

public class B {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int nodes = Integer.parseInt(st.nextToken());
        int edges = Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for (int i = 0 ; i <= nodes; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < edges; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());

            graph.get(u).add(v);
            graph.get(v).add(u);
        } 


        int [] color = new int[nodes + 1];
        int max = 0;
        for (int i = 1; i <= nodes; i++) { // for disconnected components
        if (color[i] == 0) {
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(i);
        color[i] = 1;
        int r = 1; // counts start nodes and marks it colored 
        int h = 0;
        
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            
            for (int neighbour : graph.get(curr)) {
                
                if (color[neighbour] == 0) {
                    queue.offer(neighbour);
                    if (color[curr] == 1) { 
                        color[neighbour] = 2;
                        h++;
                    }
                    else {
                        color[neighbour] = 1;
                        r++;
                    }
                }
            }
        }
        max += Math.max(r, h);
            }
        }
        
        pw.print(max);
        pw.close();
    }
}