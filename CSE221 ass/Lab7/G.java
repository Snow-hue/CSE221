package Lab7;
import java.util.*;
import java.io.*;

public class G {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int t = Integer.parseInt(br.readLine().trim());

        while(t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            int[] u = new int[m];
            int[] v = new int[m];
            long[] w = new long[m];

            for(int i = 0; i < m; i++) {
                st = new StringTokenizer(br.readLine());
                u[i] = Integer.parseInt(st.nextToken());
                v[i] = Integer.parseInt(st.nextToken());
                w[i] = Long.parseLong(st.nextToken());
            }

            long[] dist = new long[n + 1];
            Arrays.fill(dist, Long.MAX_VALUE);
            dist[1] = 0;

            // at most n - 1 rounds of relaxing every edge
            for(int round = 1; round < n; round++) {
                boolean changed = false;

                for(int i = 0; i < m; i++) {
                    if(dist[u[i]] == Long.MAX_VALUE) continue; // u not reached yet

                    if(dist[u[i]] + w[i] < dist[v[i]]) {
                        dist[v[i]] = dist[u[i]] + w[i];
                        changed = true;
                    }
                }

                if(!changed) break; // nothing improved, done early
            }

            pw.println(dist[n]);
        }
        pw.close();
    }
}