package Lab6;
import java.util.*;
import java.io.*;

public class A {
    static int courses;
    static int[] indegree;
    static int count;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int test = Integer.parseInt(br.readLine());

        while(test-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            courses = Integer.parseInt(st.nextToken());
            int reqs = Integer.parseInt(st.nextToken());

            ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
            for(int i = 0; i <= courses; i++) {
                graph.add(new ArrayList<>());
            }

            indegree = new int[courses + 1];
            for(int i = 0; i < reqs; i++) {
               st = new StringTokenizer(br.readLine());
               int u = Integer.parseInt(st.nextToken());
               int v = Integer.parseInt(st.nextToken());
               
               graph.get(u).add(v);
               indegree[v]++;
            }

            count = 0; 
            StringBuilder ans = new StringBuilder();
            Queue<Integer> q = new ArrayDeque<>();

            for(int i = 1; i <= courses; i++) {
               if(indegree[i] == 0) {
                  q.offer(i);
               }
            }
            
            while(!q.isEmpty()) {
                int curr = q.poll();
                ans.append(curr).append(" ");
                count++;

                for(int neighbor : graph.get(curr)) {
                    indegree[neighbor]--;

                    if(indegree[neighbor] == 0) {
                        q.offer(neighbor);
                    }
                }
            }

            if(count == courses) {
                pw.println(ans);
            }
            else {
                pw.println(-1);
            }
        }
        pw.close();
    }
 }

