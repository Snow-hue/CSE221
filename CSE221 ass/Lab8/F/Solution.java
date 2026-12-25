package Lab8.F;
import java.util.*;
import java.io.*;

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        int t = Integer.parseInt(br.readLine().trim());
        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            int[][] a = new int[n][2];
            for (int i = 0; i < n; i++) {
                st = new StringTokenizer(br.readLine());
                a[i][0] = Integer.parseInt(st.nextToken());
                a[i][1] = Integer.parseInt(st.nextToken());
            }
            Arrays.sort(a, (x, y) -> x[1] - y[1]);

            int[] end = new int[m];
            Arrays.fill(end, -1);

            int count = 0;
            for (int[] x : a) {
                int best = -1;
                for (int j = 0; j < m; j++)
                    if (end[j] < x[0] && (best == -1 || end[j] > end[best]))
                        best = j;

                if (best != -1) {
                    end[best] = x[1];
                    count++;
                }
            }
            pw.println(count);
        }
        pw.flush();
    }
}