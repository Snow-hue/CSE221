package Lab8.C;
import java.util.*;
import java.io.*;

public class Solution {
    static int[] p;
    static List<int[]>[] g;

    static int find(int x) {
        return p[x] == x ? x : (p[x] = find(p[x]));
    }

    // largest edge < w on the tree path u -> target, -1 if target isn't this way
    static int dfs(int u, int par, int target, int w, int best) {
        if (u == target) return best;
        for (int[] x : g[u]) {
            if (x[0] == par) continue;
            int r = dfs(x[0], u, target, w, x[1] < w ? Math.max(best, x[1]) : best);
            if (r != -1) return r;
        }
        return -1;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[][] e = new int[m][3];
        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < 3; j++) e[i][j] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(e, (x, y) -> x[2] - y[2]);

        p = new int[n + 1];
        g = new List[n + 1];
        for (int i = 1; i <= n; i++) {
            p[i] = i;
            g[i] = new ArrayList<>();
        }

        long mst = 0;
        int used = 0;
        List<int[]> unused = new ArrayList<>();
        for (int[] x : e) {
            int a = find(x[0]), b = find(x[1]);
            if (a != b) {
                p[a] = b;
                mst += x[2];
                used++;
                g[x[0]].add(new int[]{x[1], x[2]});
                g[x[1]].add(new int[]{x[0], x[2]});
            } else unused.add(x);
        }

        long ans = Long.MAX_VALUE;
        if (used == n - 1)
            for (int[] x : unused) {
                int old = dfs(x[0], 0, x[1], x[2], 0);
                if (old > 0) ans = Math.min(ans, mst + x[2] - old);
            }

        pw.println(ans == Long.MAX_VALUE ? -1 : ans);
        pw.flush();
    }
}