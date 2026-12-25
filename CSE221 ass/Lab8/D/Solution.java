package Lab8.D;
import java.util.*;
import java.io.*;

public class Solution {
    static int[] p;

    static int find(int x) {
        return p[x] == x ? x : (p[x] = find(p[x]));
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        int t = Integer.parseInt(br.readLine().trim());
        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            int s = Integer.parseInt(st.nextToken());
            int d = Integer.parseInt(st.nextToken());

            int[][] e = new int[m][3];
            for (int j = 0; j < 3; j++) {
                st = new StringTokenizer(br.readLine());
                for (int i = 0; i < m; i++) e[i][j] = Integer.parseInt(st.nextToken());
            }
            Arrays.sort(e, (x, y) -> y[2] - x[2]);

            p = new int[n + 1];
            for (int i = 1; i <= n; i++) p[i] = i;

            int ans = 0;
            for (int[] x : e) {
                p[find(x[0])] = find(x[1]);
                if (find(s) == find(d)) {
                    ans = x[2];
                    break;
                }
            }
            pw.println(ans);
        }
        pw.flush();
    }
}