package Lab6;
import java.io.*;
import java.util.*;

public class H {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int s = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());
        int n = Integer.parseInt(br.readLine());
        
        // mark forbidden combinations
        boolean[] forbidden = new boolean[10000];
        for(int i = 0; i < n; i++) {
            int f = Integer.parseInt(br.readLine().trim());
            forbidden[f] = true;
        }

        // bfs from s over all 10000
        int[] dist = new int[10000];
        Arrays.fill(dist, -1);
        Queue<Integer> q = new ArrayDeque<>();
        dist[s] = 0;
        q.offer(s);

        while(!q.isEmpty()) {
            int x = q.poll();

            for(int pow = 1; pow <= 1000; pow *= 10) {
                int d = (x / pow) % 10; // curr digit at this wheel

                int up = (d + 1) % 10;
                int down = (d + 9) % 10;

                int y1 = x - d * pow + up * pow;
                int y2 = x - d * pow + down * pow;

                if(!forbidden[y1] && dist[y1] == -1) {
                    dist[y1] = dist[x] + 1;
                    q.offer(y1);
                }

                if(!forbidden[y2] && dist[y2] == -1) {
                    dist[y2] = dist[x] + 1;
                    q.offer(y2);
                }
            }
        }

        pw.println(dist[c]);
        pw.flush();
    }
}
