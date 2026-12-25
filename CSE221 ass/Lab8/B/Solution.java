package Lab8.B;
import java.util.*;
import java.io.*;

public class Solution {
    static int[] p;

    static int find(int x) {
        return p[x] == x ? x : (p[x] = find(p[x]));
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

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
        for (int i = 1; i <= n; i++) p[i] = i;

        long total = 0;
        for (int[] edge : e) {
            int a = find(edge[0]), b = find(edge[1]);
            if (a != b) {
                p[a] = b;
                total += edge[2];
            }
        }
        System.out.println(total);
    }
}
