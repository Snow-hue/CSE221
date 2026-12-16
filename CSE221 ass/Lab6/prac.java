
package Lab6;
import java.util.*;
import java.io.*;

public class prac {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        String a = st.nextToken();
        String t = st.nextToken();

        boolean[][] edge = new boolean[26][26];
       
        for(int i = 0; i < n; i++) {
            String line = br.readLine().trim();
            int u = line.charAt(0) - 'A';
            int v = line.charAt(line.length() - 1) - 'A';

            edge[u][v] = true;
            
        }

        Queue<Integer> q = new ArrayDeque<>();
        boolean[] visited = new boolean[26];
        int src = a.charAt(a.length() - 1) - 'A';
        visited[src] = true;
        q.offer(src);

        while(!q.isEmpty()) {
            int curr = q.poll();

            for(int c = 0; c < 26; c++) {
                if(edge[curr][c] && !visited[c]) {
                    visited[c] = true;
                    q.offer(c);
                }
            }
        }

        int tar = t.charAt(0) - 'A';

        if(a.equals(t) || visited[tar]) {
            pw.println("YES");

        }
        else {
            pw.println("NO");
        }
        pw.close();
    }
}
