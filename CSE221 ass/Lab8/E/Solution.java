package Lab8.E;
import java.util.*;
import java.io.*;

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        int n = Integer.parseInt(br.readLine().trim());
        int[][] a = new int[n][2];
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            a[i][0] = Integer.parseInt(st.nextToken());
            a[i][1] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(a, (x, y) -> x[1] - y[1]);

        List<int[]> res = new ArrayList<>();
        int last = -1;
        for (int[] x : a) {
            if (x[0] > last) {
                res.add(x);
                last = x[1];
            }
        }

        pw.println(res.size());
        for (int[] x : res) pw.println(x[0] + " " + x[1]);
        pw.flush();
    }
}
