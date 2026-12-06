package Lab6;
import java.util.*;
import java.io.*;

public class G {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        String a = st.nextToken();
        String t = st.nextToken();

        // each n words is a edge, first -> last
        boolean edge[][] = new boolean[26][26];
        for(int i = 0; i < n; i++) {
            String line = br.readLine().trim();
            int u = line.charAt(0) - 'A'; // only upperCase
            int v = line.charAt(line.length() - 1) - 'A';

            edge[u][v] = true;
        }

        // bfs from last letter of a
        boolean[] visited = new boolean[26];
        Queue<Integer> q = new ArrayDeque<>();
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


        int target = t.charAt(0) - 'A';

        if(a.equals(t) || visited[target]) {
            pw.println("YES");
        }
        else {
            pw.println("NO");
        }
        pw.close();
    }
}
