package Lab6;
import java.util.*;
import java.io.*;

public class C {
    static int[] dr = {1, 2, 2, 1, -1, -2, -2, -1};
    static int[] dc = {2, 1, -1, -2, -2, -1, 1, 2}; // knight moves
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int size = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        int x1 = Integer.parseInt(st.nextToken());
        int y1 = Integer.parseInt(st.nextToken());
        int x2 = Integer.parseInt(st.nextToken());
        int y2 = Integer.parseInt(st.nextToken());

        if(x1 == x2 && y1 == y2) {
            pw.println(0);
            return;
        }

        pw.println(bfs(size, x1, y1, x2, y2));

        pw.close();
    }
    public static int bfs(int size, int x1, int y1, int x2, int y2) {
        int[][] dist = new int[size + 1][size + 1]; // 1 to N indexed
        // dist[x][y] = moves needed to reach (x, y); -1 means not reached yet
        for(int i = 0; i <= size; i++) {
            Arrays.fill(dist[i], -1);
        }

        Queue<int[]> q = new ArrayDeque<>();
        dist[x1][y1] = 0;
        q.offer(new int[] {x1, y1});

        while(!q.isEmpty()) {
            int[] curr = q.poll();
            int currR = curr[0];
            int currC = curr[1];

            for(int k = 0; k < 8; k++) {
                int nextR = currR + dr[k];
                int nextC = currC + dc[k];

                if (nextR < 1 || nextR > size || nextC < 1 || nextC > size) continue;
                    // skip if already reached
                    if(dist[nextR][nextC] != -1) continue;

                    dist[nextR][nextC] = dist[currR][currC] + 1;
                    q.offer(new int[] {nextR, nextC});
            }
        }
        return dist[x2][y2];
    }
}
